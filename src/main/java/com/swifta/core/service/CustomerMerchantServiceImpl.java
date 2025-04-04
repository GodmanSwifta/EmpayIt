package com.swifta.core.service;


import com.swifta.core.dto.CustomerDto;
import com.swifta.core.dto.CustomerMerchantDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.errors.ResourceNotFoundException;
import com.swifta.core.models.Customer;
import com.swifta.core.models.CustomerMerchant;
import com.swifta.core.models.Merchant;
import com.swifta.core.repository.CustomerMerchantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerMerchantServiceImpl implements CustomerMerchantService {

    @Autowired
    CustomerMerchantRepository customerMerchantRepository;


    @Override
    public CustomerMerchant save(CustomerMerchantDto customerMerchantDto) {
        Customer customer = new Customer();
        customer.setId(customerMerchantDto.getCustomer().getId());
        Merchant merchant = new Merchant();
        merchant.setId(customerMerchantDto.getMerchant().getId());
        return customerMerchantRepository.findByCustomerAndMerchant(customer, merchant).orElse(customerMerchantRepository.save(CustomerMerchantDto.toCustomerMerchant(customerMerchantDto)));
    }

    @Override
    public CustomerMerchant findByCustomerAndMerchant(CustomerDto customerDto, MerchantDto merchantDto) {
        Customer customer = new CustomerDto().toCustomer(customerDto);
        Merchant merchant = MerchantDto.toMerchant(merchantDto);
        return customerMerchantRepository.findByCustomerAndMerchant(customer, merchant).orElseThrow(() -> new ResourceNotFoundException("CustomerMerchant", "customer_id, merchant_id", null));
    }

//    @Override
//    public List<CustomerMerchant> findAll() {
//        return customerMerchantRepository.findAll();
//    }
//
//    @Override
//    public Page<CustomerMerchant> findAll(Pageable pageable) {
//        return customerMerchantRepository.findAll(pageable);
//    }
//
//    @Override
//    public Page<Customer> findCustomerByMerchantId(long merchantId, Pageable pageable) {
//        return customerMerchantRepository.findByMerchant(merchantId, pageable);
//    }
//
//    @Override
//    public Long countAllByMerchant(Merchant merchant) {
//        return customerMerchantRepository.countAllByMerchant(merchant);
//    }
//
//    @Override
//    public Long countAllByMerchant(Merchant merchant, LocalDate start, LocalDate end) {
//        Timestamp startTime = Timestamp.valueOf(start.atStartOfDay());
//        Timestamp endTime = Timestamp.valueOf(end.atStartOfDay());
//
//        return customerMerchantRepository.countAllByMerchantAndCreatedAtBetween(merchant, startTime, endTime);
//    }
//
//    @Override
//    public Long countByCustomerActiveAndMerchant(boolean active, Merchant merchant) {
//        return customerMerchantRepository.countByCustomer_ActiveAndMerchant(active, merchant);
//    }
//
//    @Override
//    public List<Customer> findAllCustomerMerchantWithinTime(
//            Merchant merchant, LocalDateTime start, LocalDateTime end
//    ) {
//        Timestamp startTime = Timestamp.valueOf(start);
//        Timestamp endTime = Timestamp.valueOf(end);
//        return customerMerchantRepository.findCreatedWithinTime(merchant, startTime, endTime);
//    }
//
//    @Override
//    public Page<CustomerMerchant> findAllCustomerMerchantWithinTime(
//            Merchant merchant, LocalDateTime start, LocalDateTime end, Pageable pageable
//    ) {
//        Timestamp startTime = Timestamp.valueOf(start);
//        Timestamp endTime = Timestamp.valueOf(end);
//        return customerMerchantRepository.findCreatedWithinTime(merchant, startTime, endTime, pageable);
//    }
//
//    @Override
//    public Page<CustomerMerchant> findAllCustomerMerchantWithinTime(
//            LocalDateTime start, LocalDateTime end, Pageable pageable
//    ) {
//        Timestamp startTime = Timestamp.valueOf(start);
//        Timestamp endTime = Timestamp.valueOf(end);
//        return customerMerchantRepository.findCreatedWithinTime(startTime, endTime, pageable);
//    }
//
//    @Override
//    public Page<CustomerMerchant> findAllCustomerMerchantWithinUpdatedTime(
//            LocalDateTime start, LocalDateTime end, Pageable pageable
//    ) {
//        Timestamp startTime = Timestamp.valueOf(start);
//        Timestamp endTime = Timestamp.valueOf(end);
//        return customerMerchantRepository.findUpdatedWithinTime(startTime, endTime, pageable);
//    }
//
//    @Override
//    public Page<CustomerMerchant> findAllCustomerMerchantWithinUpdatedTimeForReport(
//            LocalDateTime start, LocalDateTime end, Pageable pageable
//    ) {
//        Timestamp startTime = Timestamp.valueOf(start);
//        Timestamp endTime = Timestamp.valueOf(end);
//        return customerMerchantRepository.findUpdatedWithinTimeForReport(startTime, endTime, pageable);
//    }
//
//    @Override
//    public CustomerMerchant findCustomerMerchantByCustomerIdAndServiceId(long customerId, long serviceId) {
//        return customerMerchantRepository.findByCustomerIdAndMerchantId(customerId, serviceId);
//    }
//
//    @Override
//    public CustomerMerchant findCustomerMerchantByCustomerPhoneAndServiceId(String customerPhone, long serviceId) {
//        return customerMerchantRepository.findByCustomer_PhoneAndMerchantId(customerPhone, serviceId);
//    }
//
//    @Override
//    public Page<CustomerMerchant> findALLWithinTime(LocalDateTime startTime, LocalDateTime endTime, Pageable pageable) {
//        return customerMerchantRepository.findCreatedWithinTime(Timestamp.valueOf(startTime), Timestamp.valueOf(endTime), pageable);
//    }
}
