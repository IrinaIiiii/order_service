package ru.continent.order_service.conroller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import ru.continent.order_service.model.dto.CustomerDto;
import ru.continent.order_service.service.CustomerService;

import java.util.UUID;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/customers")
public class CustomerController {

    //    POST /customers — создание клиента
//    GET /customers/{id} — получение клиента

    private final CustomerService customerService;

    @PostMapping()
    public void saveCustomer(@RequestBody @Valid CustomerDto customerDto){
        customerService.saveCustomer(customerDto);
    }

    @GetMapping("/{id}")
    public CustomerDto getCustomer (@PathVariable UUID id) {
        return customerService.getCustomer(id);
    }

}
