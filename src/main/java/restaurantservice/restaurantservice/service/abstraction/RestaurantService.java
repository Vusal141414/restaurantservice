package restaurantservice.restaurantservice.service.abstraction;


import org.springframework.stereotype.Service;
import restaurantservice.restaurantservice.dto.request.RestaurantRequest;
import restaurantservice.restaurantservice.dto.response.RestaurantResponse;

import java.util.List;

@Service
public interface RestaurantService {
    RestaurantResponse save(RestaurantRequest request);
    RestaurantResponse findById(Long id);
    List<RestaurantResponse> findAll();
}