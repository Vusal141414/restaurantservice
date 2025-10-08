package restaurantservice.restaurantservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import restaurantservice.restaurantservice.RestaurantCreatedEvent;
import restaurantservice.restaurantservice.dao.entity.Restaurant;
import restaurantservice.restaurantservice.dao.repository.RestaurantRepository;
import restaurantservice.restaurantservice.dto.request.RestaurantRequest;
import restaurantservice.restaurantservice.dto.response.RestaurantResponse;
import restaurantservice.restaurantservice.service.abstraction.RestaurantService;
import restaurantservice.restaurantservice.util.CacheUtil;

import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import static lombok.AccessLevel.PRIVATE;
import static restaurantservice.restaurantservice.enums.RestaurantStatus.ACTIVE;

@Service
@FieldDefaults(level =PRIVATE,makeFinal=true)
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {
    RestaurantRepository restaurantRepository;
    CacheUtil cacheUtil;
    KafkaTemplate<String, RestaurantCreatedEvent> kafkaTemplate;

    public RestaurantResponse save(RestaurantRequest request) {
        Restaurant restaurant = Restaurant.builder()
                .name(request.getName())
                .address(request.getAddress())
                .status(ACTIVE)
                .build();

        Restaurant saved = restaurantRepository.save(restaurant);

        RestaurantCreatedEvent event = RestaurantCreatedEvent.builder()
                .id(saved.getId())
                .name(saved.getName())
                .address(saved.getAddress())
                .build();

        kafkaTemplate.send("restaurant-topic", event);

        String cacheKey = "restaurant:" + saved.getId();
        RestaurantResponse response = RestaurantResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .address(saved.getAddress())
                .build();

        cacheUtil.saveToCache(cacheKey, response, 10L, ChronoUnit.MINUTES);

        return response;
    }

    public RestaurantResponse findById(Long id) {
        String cacheKey = "restaurant:" + id;
        RestaurantResponse cached = cacheUtil.getBucket(cacheKey);
        if (cached != null) {
            return cached;
        }
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found!"));

        RestaurantResponse response = RestaurantResponse.builder()
                .id(restaurant.getId())
                .name(restaurant.getName())
                .address(restaurant.getAddress())
                .build();
        cacheUtil.saveToCache(cacheKey, response, 10L, ChronoUnit.MINUTES);
        return response;
    }

    public List<RestaurantResponse> findAll() {
        String cacheKey = "restaurant:all";
        List<RestaurantResponse> cached = cacheUtil.getBucket(cacheKey);
        if (cached != null) return cached;

        List<RestaurantResponse> responses = restaurantRepository.findAll().stream()
                .map(r -> RestaurantResponse.builder()
                        .id(r.getId())
                        .name(r.getName())
                        .address(r.getAddress())
                        .build())
                .collect(Collectors.toList());

        cacheUtil.saveToCache(cacheKey, responses, 5L, ChronoUnit.MINUTES);
        return responses;
    }
}
