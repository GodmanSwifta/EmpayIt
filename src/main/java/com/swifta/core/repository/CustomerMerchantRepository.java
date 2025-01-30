package com.swifta.core.repository;


import com.swifta.core.models.Customer;
import com.swifta.core.models.CustomerMerchant;
import com.swifta.core.models.Merchant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;

@Transactional
@Repository
public interface CustomerMerchantRepository extends JpaRepository<CustomerMerchant, Long> {

    @Query("Select cs.customer from CustomerMerchant cs where cs.merchant.id = ?1")
    Page<Customer> findByMerchant(long serviceId, Pageable pageable);
//
//    Long countDistinctCustomerByMerchant(Merchant merchant);
//
    Long countAllByMerchant(Merchant merchant);

    Long countAllByMerchantAndCreatedAtBetween(Merchant merchant, Timestamp startTime, Timestamp endTime);
//
//    Long countByCustomer_ActiveAndMerchant(boolean active, Merchant merchant);
//
//    CustomerMerchant findByCustomerIdAndMerchantId(long customerId, long merchantId);
//
//    CustomerMerchant findByCustomerId(long customerId);
//
//    CustomerMerchant findByCustomer_PhoneAndMerchantId(String phone, long merchantId);
//
//    @Query("SELECT c.customer from CustomerMerchant c where c.merchant=?1 and c.createdAt between ?2 and ?3")
//    List<Customer> findCreatedWithinTime(Merchant merchant, Timestamp startTime, Timestamp endTime);
//
//    @Query("SELECT c from CustomerMerchant c where c.merchant=?1 and c.createdAt between ?2 and ?3")
//    Page<CustomerMerchant> findCreatedWithinTime(Merchant merchant, Timestamp startTime, Timestamp endTime, Pageable pageable);
//
//    @Query("SELECT c from CustomerMerchant c where c.createdAt between ?1 and ?2")
//    Page<CustomerMerchant> findCreatedWithinTime(Timestamp startTime, Timestamp endTime, Pageable pageable);
//
//    @Query("SELECT c from CustomerMerchant c where c.updatedAt between ?1 and ?2")
//    Page<CustomerMerchant> findUpdatedWithinTime(Timestamp startTime, Timestamp endTime, Pageable pageable);
//
//    @Query("SELECT c from CustomerMerchant c where (c.daasActive=true and c.updatedAt <= ?2 ) or c.updatedAt between ?1 and ?2")
//    Page<CustomerMerchant> findUpdatedWithinTimeForReport(Timestamp startTime, Timestamp endTime, Pageable pageable);
//
//    @Modifying
//    @Query("update CustomerMerchant c set c.active = false where c.merchant.id=?1 and c.customer.phone in (select l.phone from ArmLeads l)")
//    int updateNonActiveLead(Long merchantId);
//
//    @Query("SELECT c from CustomerMerchant c where c.customer.phone=?1 and c.merchant=?2")
//    CustomerMerchant findCustomerForServiceModel(String phone, Merchant merchant);
}
