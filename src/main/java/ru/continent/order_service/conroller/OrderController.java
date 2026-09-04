package ru.continent.order_service.conroller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.continent.order_service.model.dto.OrderDto;
import ru.continent.order_service.service.OrderService;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

//    POST /orders — создание заказа
//    GET /orders/{id} — получение заказа по id
//    GET /orders — список заказов с фильтрацией
//    POST /orders/{id}/confirm — подтверждение

    private final OrderService orderService;

    @PostMapping
    public void createOrder(@RequestBody @Valid OrderDto orderDto) {
        orderService.createOrder(orderDto);
    }

    @GetMapping("/{id}")
    public OrderDto getOrder(@PathVariable UUID id) {
       return orderService.getOrder(id);
    }

    @PostMapping("/{id}/confirm")
    public void confirmOrder(@PathVariable UUID id) {
        orderService.confirmOrder(id);
    }

    @PostMapping("/{id}/cancel")
    public void cancelledOrder(@PathVariable UUID id) {
        orderService.cancelledOrder(id);
    }


}
