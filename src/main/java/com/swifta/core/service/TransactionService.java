package com.swifta.core.service;

import com.swifta.core.dto.request.CreateTransactionRequest;
import com.swifta.core.dto.request.InitiatePaymentRequest;
import com.swifta.core.responses.CreateTransactionResponse;

public interface TransactionService {

    CreateTransactionResponse createTransaction(CreateTransactionRequest request);

    void initiatePayment(InitiatePaymentRequest request);
}