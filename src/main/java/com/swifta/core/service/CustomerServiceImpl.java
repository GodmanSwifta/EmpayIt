package com.swifta.core.service;

import com.swifta.core.dto.CustomerDto;
import com.swifta.core.dto.CustomerMerchantDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.helper.IdConfig;
import com.swifta.core.models.Customer;
import com.swifta.core.models.CustomerMerchant;
import com.swifta.core.repository.ClientRepository;
import com.swifta.core.repository.CustomerMerchantRepository;
import com.swifta.core.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@RequiredArgsConstructor
@Service
public class CustomerServiceImpl extends ClientServiceImpl<CustomerDto, Customer> implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMerchantService customerMerchantService;
    private final MerchantService merchantService;
    private final CustomerMerchantRepository customerMerchantRepository;

    @Override
    public CustomerDto save(CustomerDto customerDto) {

        //TODO: Azeez, check that customer exists before saving : This has been handled in linr 29 and 33
        MerchantDto merchantDto = merchantService.findByMerchantId(customerDto.getMerchantId());
        Optional<Customer> optionalCustomer = customerRepository.findByPhone(customerDto.getPhone());
        if(!optionalCustomer.isPresent())
            throw new ResourceNotFoundException("Customer", "Phone", customerDto.getPhone());
        customerDto = super.save(customerDto);

        CustomerMerchantDto customerMerchantDto = new CustomerMerchantDto(customerDto, merchantDto);
        CustomerMerchant customerMerchant = customerMerchantService.findByCustomerAndMerchant(customerDto, merchantDto);
        if(customerMerchant == null)
            throw new ResourceNotFoundException("CustomerMerchant", "CustomerMerchant", "");
        customerMerchantService.save(customerMerchantDto);

        return customerDto;

    }

    @Override
    public Customer saveDummyCustomer(String msisdn, String merchantId) {
        var customerMerchant = customerMerchantRepository.findCustomerMerchant(msisdn, merchantId);
        if (customerMerchant.isPresent()) {
            return customerMerchant.get().getCustomer();
        }
        var customer = customerRepository.findByPhone(msisdn).orElse(Customer.builder()
                .userId(IdConfig.generateCustomerId())
                .phone(msisdn)
                .build());

        return customerMerchantRepository.save(CustomerMerchant.builder()
                .customer(customer)
                .merchant(merchantService.getByMerchantId(merchantId))
                .build()).getCustomer();
    }


    public ClientRepository getRepository() {
        return customerRepository;
    }
}
