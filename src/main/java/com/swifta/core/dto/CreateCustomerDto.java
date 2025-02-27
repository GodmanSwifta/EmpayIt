package com.swifta.core.dto;

import com.swifta.core.models.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateCustomerDto {
    private long id;
    private String phone;
    private String userId;
    private String firstName;
    private String lastName;



    public CreateCustomerDto(Customer customer) {
        this.id = customer.getId();
        this.phone = customer.getPhone();
        this.firstName = customer.getFirstName();
        this.lastName = customer.getLastName();
        this.userId = customer.getUserId();

    }
}
