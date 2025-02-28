package com.swifta.core.responses;


import com.swifta.core.models.Customer;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerResponse {
    private long Id;
    private String phone;
    private String firstName;
    private String lastName;
    private String userId;

    public CustomerResponse(Customer customer) {
        this.Id = customer.getId();
        this.phone = customer.getPhone();
        this.firstName= customer.getFirstName();
        this.lastName= customer.getLastName();
        this.userId = customer.getUserId();
    }
}
