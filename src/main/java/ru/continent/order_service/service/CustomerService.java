package ru.continent.order_service.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.continent.order_service.mapper.CustomerMapper;
import ru.continent.order_service.model.dto.CustomerDto;
import ru.continent.order_service.model.entity.Customer;
import ru.continent.order_service.repository.CustomerRepository;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerService {


    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    @Transactional
    public void saveCustomer (CustomerDto customerDto) {
        Customer customer = customerMapper.toEntity((customerDto));
        customerRepository.save(customer);

    }

    @Transactional
    public CustomerDto getCustomer (UUID id) {
        Customer customer = customerRepository.findById(id).orElseThrow();
        return customerMapper.toDto(customer);
    }
}
