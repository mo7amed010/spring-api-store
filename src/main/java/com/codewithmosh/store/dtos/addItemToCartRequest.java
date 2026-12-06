package com.codewithmosh.store.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class addItemToCartRequest {
    @NotNull(message = "productId is required")
    private Long productId;
}
