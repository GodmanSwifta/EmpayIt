package com.swifta.core.dto;

import com.swifta.core.models.Customer;
import com.swifta.core.request.CustomerRequest;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto extends ClientDto {

    private String merchantId;

    public CustomerDto(Customer customer) {
        this.setId(customer.getId());
        this.setUserId(customer.getUserId());
        this.setPhone(customer.getPhone());
        this.setActive(customer.isActive());
        this.setDeleted(customer.getDeleted());
        this.setToken(customer.getToken());
    }

    public CustomerDto(CustomerRequest customerRequest) {
        this.setPhone(customerRequest.getPhone());
        this.setFirstName(customerRequest.getFirstName());
        this.setLastName(customerRequest.getLastName());
    }


    public static Customer toCustomer(CustomerDto customerDto) {
        Customer customer = new Customer();
        customer.setPhone(customerDto.getPhone());
        customer.setId(customerDto.getId());
        customer.setUserId(customerDto.getUserId());
        customer.setActive(customerDto.isActive());
        customer.setDeleted(customerDto.getDeleted());
        customer.setToken(customerDto.getToken());
        return customer;
    }

}
