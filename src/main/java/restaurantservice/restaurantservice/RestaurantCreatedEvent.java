package restaurantservice.restaurantservice;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RestaurantCreatedEvent {
    private Long id;
    private String name;
    private String address;
}
