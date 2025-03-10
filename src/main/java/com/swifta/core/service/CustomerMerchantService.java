package com.swifta.core.service;


import com.swifta.core.dto.CustomerDto;
import com.swifta.core.dto.CustomerMerchantDto;
import com.swifta.core.dto.MerchantDto;
import com.swifta.core.models.Customer;
import com.swifta.core.models.CustomerMerchant;
import com.swifta.core.models.Merchant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface CustomerMerchantService {

    CustomerMerchant save(CustomerMerchantDto customerMerchant);

    CustomerMerchant findByCustomerAndMerchant(CustomerDto customerDto, MerchantDto merchantDto);

//    List<CustomerMerchant> findAll();
//
//    Page<CustomerMerchant> findAll(Pageable pageable);
//
//    Page<Customer> findCustomerByMerchantId(long merchantId, Pageable pageable);
//
//    Long countAllByMerchant(Merchant merchant);
//
//    Long countAllByMerchant(Merchant merchant, LocalDate start, LocalDate end);
//
//    Long countByCustomerActiveAndMerchant(boolean active, Merchant merchant);
//
//    List<Customer> findAllCustomerMerchantWithinTime(
//            Merchant merchant, LocalDateTime startTime, LocalDateTime endTime
//    );
//
//    Page<CustomerMerchant> findAllCustomerMerchantWithinTime(
//            Merchant merchant, LocalDateTime start, LocalDateTime end, Pageable pageable
//    );
//
//    Page<CustomerMerchant> findAllCustomerMerchantWithinTime(
//            LocalDateTime start, LocalDateTime end, Pageable pageable
//    );
//
//    Page<CustomerMerchant> findAllCustomerMerchantWithinUpdatedTime(
//            LocalDateTime start, LocalDateTime end, Pageable pageable
//    );
//
//    Page<CustomerMerchant> findAllCustomerMerchantWithinUpdatedTimeForReport(
//            LocalDateTime start, LocalDateTime end, Pageable pageable
//    );
//
//    CustomerMerchant findCustomerMerchantByCustomerIdAndServiceId(long customerId, long serviceId);
//
//    CustomerMerchant findCustomerMerchantByCustomerPhoneAndServiceId(String customerPhone, long serviceId);
//
//    Page<CustomerMerchant> findALLWithinTime(LocalDateTime startTime, LocalDateTime endTime, Pageable pageable);

}