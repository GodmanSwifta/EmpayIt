package com.swifta.core.dto;

import com.swifta.core.models.CustomerMerchant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class CustomerMerchantDto {

    private long id;

    private CustomerDto customer;
    private MerchantDto merchant;

    public CustomerMerchantDto() {
    }

    public CustomerMerchantDto(CustomerDto customer, MerchantDto merchant) {
        this(customer, merchant, true);
    }

    public CustomerMerchantDto(CustomerDto customer, MerchantDto merchant, boolean active) {
        this.customer = customer;
        this.merchant = merchant;
    }

    public CustomerMerchantDto(CustomerDto customer, MerchantDto merchant, boolean active, String customerNo) {
        this.customer = customer;
        this.merchant = merchant;
    }


    public static CustomerMerchant toCustomerMerchant(CustomerMerchantDto customerMerchantDto) {
        CustomerMerchant customerMerchant = new CustomerMerchant();
        customerMerchant.setCustomer(new CustomerDto().toCustomer(customerMerchantDto.getCustomer()));
        customerMerchant.setMerchant(MerchantDto.toMerchant(customerMerchantDto.getMerchant()));
        return customerMerchant;
    }
}
