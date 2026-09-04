package ru.continent.order_service.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.order_service.mapper.OrderMapper;
import ru.continent.order_service.model.dto.OrderDto;
import ru.continent.order_service.model.entity.Order;
import ru.continent.order_service.model.enums.OrderStatus;
import ru.continent.order_service.repository.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j
@RequiredArgsConstructor
@Service
public class OrderService {

//    POST /orders — создание заказа
//    GET /orders/{id} — получение заказа по id
//    GET /orders — список заказов с фильтрацией
//    POST /orders/{id}/confirm — подтверждение заказа
//    POST /orders/{id}/cancel — отмена заказа
//    POST /customers — создание клиента
//    GET /customers/{id} — получение клиента

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public void createOrder(OrderDto orderDto){
        Order order = orderMapper.toEntity(orderDto);
        orderRepository.save(order);
    }

    @Transactional
    public OrderDto getOrder(UUID id) {
        Order order =  orderRepository.findById(id).orElseThrow();
        return orderMapper.toDto(order);
    }

    @Transactional
    public List<OrderDto> getOrderListDto (){
         List<OrderDto> orderListDto = new ArrayList<>();
         // здесь логика должна быть фо фильтру входящему
         return  orderListDto;
    }

    @Transactional
    public void confirmOrder(UUID id) {
        Order order =  orderRepository.findById(id).orElseThrow();
        order.setOrderStatus(OrderStatus.CONFIRMED);
    }

    @Transactional
    public void cancelledOrder(UUID id) {
        Order order =  orderRepository.findById(id).orElseThrow();
        order.setOrderStatus(OrderStatus.CANCELLED);
    }





}
