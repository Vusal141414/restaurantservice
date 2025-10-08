package restaurantservice.restaurantservice.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ExceptionConstants {
    UNEXPECTED_EXCEPTION("UNEXPECTED_ERROR", "An unexpected error occurred"),
    HTTP_METHOD_IS_NOT_CORRECT("METHOD_NOT_ALLOWED", "HTTP method is not supported for this endpoint"),
    RESTAURANT_NOT_FOUND("RESTAURANT_NOT_FOUND", "Restaurant not found"),
    VALIDATION_ERROR("VALIDATION_ERROR", "Validation failed");

    private final String code;
    private final String message;
}
