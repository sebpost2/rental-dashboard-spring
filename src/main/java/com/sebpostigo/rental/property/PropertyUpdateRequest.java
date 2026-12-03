package com.sebpostigo.rental.property;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record PropertyUpdateRequest(
		@Pattern(regexp = "(?s).*\\S.*", message = "must not be blank") @Size(min = 1, max = 200) String name,
		@Pattern(regexp = "(?s).*\\S.*", message = "must not be blank") @Size(min = 1, max = 500) String address,
		@Size(max = 50) String propertyType,
		@Size(min = 3, max = 3) String currency) {
}
