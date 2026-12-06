package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateCartItemDTO {
    @NotNull(message = "you must provide a quantity")
    @Min(value = 1, message = "the quantity should be more than Zero")
    @Max(value = 99, message = "the Quantity should be less than 100")
    private Integer quantity;
}
