package ru.continent.order_service.mapper;


import org.springframework.stereotype.Component;
import ru.continent.order_service.model.dto.OrderDto;
import ru.continent.order_service.model.entity.Customer;
import ru.continent.order_service.model.entity.Order;

@Component
public class OrderMapper {

    public OrderDto toDto(Order order){
        OrderDto orderDto = new OrderDto();
        orderDto.setId(order.getId());
        orderDto.setTotalAmount(order.getTotalAmount());
        orderDto.setCreatedAt(order.getCreatedAt());
        orderDto.setUpdatedAt(order.getUpdatedAt());
        orderDto.setOrderStatus(order.getOrderStatus());
        orderDto.setCustomerId(order.getCustomer().getId());
        return  orderDto;
    }

    public Order toEntity(OrderDto orderDto) {
        Order order = new Order();
        order.setId(orderDto.getId());
        order.setTotalAmount(orderDto.getTotalAmount());
        order.setCreatedAt(orderDto.getCreatedAt());
        order.setUpdatedAt(orderDto.getUpdatedAt());
        order.setOrderStatus(orderDto.getOrderStatus());
        order.setCustomer(Customer.builder()
                .id(orderDto.getCustomerId())
                .build());

         return order;
    }
}
