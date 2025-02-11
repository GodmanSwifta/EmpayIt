package com.swifta.core.dto;

import com.swifta.core.models.Client;
import com.swifta.core.models.Customer;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CustomerDto extends ClientDto{

    private String merchantId;

    public CustomerDto(Customer customer) {
        super(customer);
//        this.setMerchantId(customer.get);
    }


    public Customer toCustomer (CustomerDto customerDto) {
        Customer customer = (Customer) super.toClient(customerDto);
        return customer;
    }

}
