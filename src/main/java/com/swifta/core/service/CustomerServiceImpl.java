package com.swifta.core.service;

import com.swifta.core.dto.CustomerDto;
import com.swifta.core.dto.CustomerMerchantDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Customer;
import com.swifta.core.models.CustomerMerchant;
import com.swifta.core.repository.ClientRepository;
import com.swifta.core.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class CustomerServiceImpl extends ClientServiceImpl<CustomerDto, Customer> implements CustomerService{
    private final CustomerRepository customerRepository;
    private final CustomerMerchantService customerMerchantService;
    private final MerchantService merchantService;

    @Override
    public CustomerDto save(CustomerDto customerDto) {

        MerchantDto merchantDto = merchantService.findByMerchantId(customerDto.getMerchantId());

        customerDto = super.save(customerDto);

        CustomerMerchantDto customerMerchantDto = new CustomerMerchantDto(customerDto, merchantDto);

        customerMerchantService.save(customerMerchantDto);

        return customerDto;

    }



    public ClientRepository getRepository() {
        return customerRepository;
    }
}
