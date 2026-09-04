package ru.continent.order_service.mapper;

import org.springframework.stereotype.Component;
import ru.continent.order_service.model.dto.PaymentDto;
import ru.continent.order_service.model.entity.Order;
import ru.continent.order_service.model.entity.Payment;

@Component
public class PaymentMapper {

    public Payment toEntity (PaymentDto paymentDto) {
        Payment payment = new Payment();
        payment.setId(paymentDto.getId());
        payment.setPaymentStatus(paymentDto.getPaymentStatus());
        payment.setAmount(paymentDto.getAmount());
        payment.setCreatedAt(paymentDto.getCreatedAt());
        payment.setOrder(Order.builder().id(paymentDto.getOrderId()).build());
        return payment;
    }

    public PaymentDto toDto (Payment payment) {
        return PaymentDto.builder()
                .id(payment.getId())
                .orderId(payment.getOrder().getId())
                .amount(payment.getAmount())
                .paymentStatus(payment.getPaymentStatus())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
