package com.swifta.core.dto;


import com.swifta.core.models.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerResponseDto {
    private long Id;
    private String phone;
    private String firstName;
    private String lastName;
    private String userId;

    public CustomerResponseDto(Customer customer) {
        this.Id = customer.getId();
        this.phone = customer.getPhone();
        this.firstName= customer.getFirstName();
        this.lastName= customer.getLastName();
        this.userId = customer.getUserId();
    }
}
