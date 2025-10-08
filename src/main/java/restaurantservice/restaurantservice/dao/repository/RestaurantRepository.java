package restaurantservice.restaurantservice.dao.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import restaurantservice.restaurantservice.dao.entity.Restaurant;
import restaurantservice.restaurantservice.enums.RestaurantStatus;

import java.util.List;
import java.util.Optional;

public interface RestaurantRepository extends JpaRepository<Restaurant,Long> {
    Optional<Restaurant> findByIdAndStatusIn(Long id, List<RestaurantStatus> statuses);
}
