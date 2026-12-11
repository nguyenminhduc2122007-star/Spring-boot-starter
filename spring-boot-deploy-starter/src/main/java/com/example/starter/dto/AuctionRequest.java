package com.example.starter.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.Instant;

public record AuctionRequest(
        @NotNull(message = "ID sản phẩm không được để trống")
        Long productId,

        @NotBlank(message = "Tiêu đề không được để trống")
        String title,

        @NotBlank(message = "Mô tả không được để trống")
        String descriptions,

        @NotNull(message = "Thời gian bắt đầu không được để trống")
        @FutureOrPresent(message = "Thời gian bắt đầu phải là hiện tại hoặc tương lai")
        Instant startTime,

        @NotNull(message = "Thời gian kết thúc không được để trống")
        @Future(message = "Thời gian kết thúc phải trong tương lai")
        Instant endTime
) {}
