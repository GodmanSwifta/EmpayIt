package com.swifta.core.dto;

import com.swifta.core.models.Customer;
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
        super(customer);
//        this.setMerchantId(customer.get);
    }


    public Customer toCustomer(CustomerDto customerDto) {
        Customer customer = (Customer) super.toClient(customerDto);
        return customer;
    }

}
