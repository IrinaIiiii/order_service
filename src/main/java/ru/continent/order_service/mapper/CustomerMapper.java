package ru.continent.order_service.mapper;

import org.springframework.stereotype.Component;
import ru.continent.order_service.model.dto.CustomerDto;
import ru.continent.order_service.model.entity.Customer;

@Component
public class CustomerMapper {

    public CustomerDto toDto(Customer customer){
        CustomerDto customerDto = new CustomerDto();
        customerDto.setId(customer.getId());
        customerDto.setName(customer.getName());
        customerDto.setEmail(customer.getEmail());
        customerDto.setCompanyName(customer.getCompanyName());
        customerDto.setCreatedAt(customer.getCreatedAt());
        return customerDto;
    }

    public Customer toEntity(CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setId(customerDto.getId());
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setCompanyName(customerDto.getCompanyName());
        customer.setCreatedAt(customerDto.getCreatedAt());
        return customer;
    }
}
