package ru.continent.order_service.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.continent.order_service.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class OrderDto {

//    id: UUID
//    orderNumber: String (human-readable)
//    userId: UUID (ссылка на User Service)
//    items: List<OrderItem> (OneToMany, cascade)
//    totalAmount: BigDecimal
//    currency: String
//    status: enum {CREATED, RESERVED, PAID, SHIPPED, CANCELLED, FAILED}
//    createdAt, updatedAt
//    shippingAddress: Address (embeddable)
//    paymentInfo: PaymentInfo (embeddable or placeholder

    private UUID id;
    private UUID customerId;
    private BigDecimal totalAmount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private OrderStatus orderStatus;


}
