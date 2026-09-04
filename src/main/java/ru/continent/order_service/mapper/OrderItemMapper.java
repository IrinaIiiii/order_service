package ru.continent.order_service.mapper;

import jakarta.persistence.Column;
import org.springframework.stereotype.Component;
import ru.continent.order_service.model.dto.OrderItemDto;
import ru.continent.order_service.model.entity.Order;
import ru.continent.order_service.model.entity.OrderItem;

@Component
public class OrderItemMapper {

    public OrderItemDto toDto(OrderItem orderItem){
        OrderItemDto orderItemDto = new OrderItemDto();
        orderItemDto.setId(orderItem.getId());
        orderItemDto.setProductId(orderItem.getProductId());
        orderItemDto.setSku(orderItem.getSku());
        orderItemDto.setProductName(orderItem.getProductName());
        orderItemDto.setQuantity(orderItem.getQuantity());
        orderItemDto.setPrice(orderItem.getPrice());
        orderItemDto.setOrderId(orderItem.getOrder().getId());
        return orderItemDto;
    }

    public OrderItem toEntity(OrderItemDto orderItemDto) {

        return OrderItem.builder()
                .id(orderItemDto.getId())
                .productId(orderItemDto.getProductId())
                .sku(orderItemDto.getSku())
                .productName(orderItemDto.getProductName())
                .quantity(orderItemDto.getQuantity())
                .price(orderItemDto.getPrice())
                .order(Order.builder()
                        .id(orderItemDto.getId())
                        .build())
                .build();
    }
}
