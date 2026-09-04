package ru.continent.order_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.continent.order_service.model.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PaymentDto {

    private UUID id;
    private UUID orderId;
    private BigDecimal amount;
    private LocalDateTime createdAt;
    private PaymentStatus paymentStatus;
}
