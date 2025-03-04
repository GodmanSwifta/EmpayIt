package com.swifta.core.dto.request;

import com.swifta.core.models.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateCustomerRequest {
    private long id;
    private String phone;
    private String userId;
    private String firstName;
    private String lastName;



    public CreateCustomerRequest(Customer customer) {
        this.id = customer.getId();
        this.phone = customer.getPhone();
        this.firstName = customer.getFirstName();
        this.lastName = customer.getLastName();
        this.userId = customer.getUserId();

    }
}
