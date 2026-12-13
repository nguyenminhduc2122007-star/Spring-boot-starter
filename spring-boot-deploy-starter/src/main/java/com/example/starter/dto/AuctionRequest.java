package com.example.starter.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;

public record AuctionRequest(
        @NotBlank(message = "Tiêu đề không được để trống")
        String title,

        String description,

        @NotNull(message = "Category ID không được để trống")
        Long categoryId,

        String location,
        String imageUrl,

        @NotNull(message = "Giá khởi điểm không được để trống")
        @Positive(message = "Giá khởi điểm phải lớn hơn 0")
        BigDecimal startingBid,

        @NotNull(message = "Bước giá không được để trống")
        @Positive(message = "Bước giá phải lớn hơn 0")
        BigDecimal bidIncrement,

        @NotNull(message = "Thời gian bắt đầu không được để trống")
        @FutureOrPresent(message = "Thời gian bắt đầu phải là hiện tại hoặc tương lai")
        Instant startAt,

        @NotNull(message = "Thời gian kết thúc không được để trống")
        @Future(message = "Thời gian kết thúc phải trong tương lai")
        Instant endAt
) {}