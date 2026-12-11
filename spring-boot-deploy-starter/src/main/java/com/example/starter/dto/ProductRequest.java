package com.example.starter.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank(message = "Tên sản phẩm không được để trống")
        String name,

        @NotNull(message = "Giá sản phẩm không được để trống")
        @Positive(message = "Giá sản phẩm phải lớn hơn 0")
        BigDecimal price
){} 
