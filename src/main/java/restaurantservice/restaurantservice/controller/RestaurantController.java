package restaurantservice.restaurantservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import restaurantservice.restaurantservice.service.abstraction.RestaurantService;
import restaurantservice.restaurantservice.dto.request.RestaurantRequest;
import restaurantservice.restaurantservice.dto.response.RestaurantResponse;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    @PostMapping("/post")
    @ResponseStatus(HttpStatus.CREATED)
    public RestaurantResponse createRestaurant(@RequestBody RestaurantRequest request) {
        return restaurantService.save(request);
    }

    @GetMapping("/get/{id}")
    @ResponseStatus(HttpStatus.OK)
    public RestaurantResponse getRestaurant(@PathVariable Long id) {

        return restaurantService.findById(id);
    }

    @GetMapping("/getAllRestaurants")
    @ResponseStatus(HttpStatus.OK)
    public List<RestaurantResponse> getAllRestaurants() {

        return restaurantService.findAll();
    }
}
