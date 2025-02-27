package com.swifta.core.repository;

import com.swifta.core.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface TransactionRepository extends JpaRepository<Transaction, Long>, JpaSpecificationExecutor<Transaction> {
    Optional<Transaction> findByTransactionId(String transactionId);

    Optional<Transaction> findByMerchant_MerchantIdAndTransactionId(String merchantId, String transactionId);

    Optional<Transaction> findByReference(String reference);
}
