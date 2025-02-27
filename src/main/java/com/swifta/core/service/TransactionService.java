package com.swifta.core.service;

import com.swifta.core.dto.filters.TransactionFilter;
import com.swifta.core.dto.request.CreateTransactionRequest;
import com.swifta.core.dto.request.InitiatePaymentRequest;
import com.swifta.core.models.Transaction;
import com.swifta.core.responses.CreateTransactionResponse;
import com.swifta.core.responses.InitiatePaymentResponse;
import org.springframework.data.domain.Page;

public interface TransactionService {

    CreateTransactionResponse createTransaction(CreateTransactionRequest request);

    InitiatePaymentResponse initiatePayment(InitiatePaymentRequest request);

    Page<Transaction> listTransactions(String merchantId, TransactionFilter request, int page, int pageSize);

    Transaction getTransaction(String merchantId, String transactionId);

    Transaction getTransactionByReference(String reference);
}