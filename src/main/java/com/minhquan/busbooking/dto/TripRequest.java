package com.minhquan.busbooking.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TripRequest(
        @NotNull(message = "Phải chọn tuyến") Long routeId,
        @NotNull(message = "Phải chọn xe") Long busId,
        @NotNull(message = "Phải nhập giờ khởi hành")
        @Future(message = "Giờ khởi hành phải ở tương lai") LocalDateTime departureTime,
        @NotNull(message = "Phải nhập giá vé")
        @Positive(message = "Giá vé phải lớn hơn 0") BigDecimal price
) {
}