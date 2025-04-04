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
import java.util.Optional;

@Transactional
@Repository
public interface CustomerMerchantRepository extends JpaRepository<CustomerMerchant, Long> {

    @Query("Select cs.customer from CustomerMerchant cs where cs.merchant.id = ?1")
    Page<Customer> findByMerchant(long serviceId, Pageable pageable);

    @Query("Select cm from CustomerMerchant cm where cm.customer.phone = ?1 and cm.merchant.merchantId = ?2")
    Optional<CustomerMerchant> findCustomerMerchant(String msisdn, String merchantId);

    Optional<CustomerMerchant> findByCustomerAndMerchant(Customer customer, Merchant merchant);
}
