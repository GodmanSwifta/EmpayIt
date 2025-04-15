package com.swifta.core.controller;

import com.swifta.core.constant.ResponseStatusCode;
import com.swifta.core.dto.filters.TransactionFilter;
import com.swifta.core.dto.request.CreateTransactionRequest;
import com.swifta.core.dto.request.InitiatePaymentRequest;
import com.swifta.core.responses.*;
import com.swifta.core.service.TransactionService;
import com.swifta.core.service.UtilityService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.Explode;
import io.swagger.v3.oas.annotations.enums.ParameterStyle;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/create")
    public ResponseEntity<AppSuccessResponse<CreateTransactionResponse>> create(@RequestBody CreateTransactionRequest request) {

        var result = transactionService.createTransaction(request);
        AppSuccessResponse<CreateTransactionResponse> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", result);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @PostMapping("/pay")
    public ResponseEntity<AppSuccessResponse<InitiatePaymentResponse>> makePayment(@RequestBody InitiatePaymentRequest request) {

        var result = transactionService.initiatePayment(request);
        AppSuccessResponse<InitiatePaymentResponse> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", result);
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }


    @GetMapping
    public ResponseEntity<AppSuccessResponse<PageData<TransactionResponse>>> getTransactions(@Parameter(explode = Explode.TRUE, style = ParameterStyle.FORM)
                                                                                             TransactionFilter request,
                                                                                             @RequestParam(defaultValue = "1") int page,
                                                                                             @RequestParam(defaultValue = "20") int pageSize) {

        var transactions = transactionService.listTransactions(request.getMerchantId(), request, page, pageSize)
                .map(TransactionResponse::new);
        AppSuccessResponse<PageData<TransactionResponse>> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", PageData.getDataFromPage(transactions));
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<AppSuccessResponse<TransactionResponse>> getTransaction(@RequestParam(required = false) String merchantId, @PathVariable String transactionId) {
        var result = transactionService.getTransaction(merchantId, transactionId);
        AppSuccessResponse<TransactionResponse> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", new TransactionResponse(result));
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }

    @GetMapping("/by-reference/{reference}")
    public ResponseEntity<AppSuccessResponse<TransactionResponse>> getTransactionByReference(@PathVariable String reference) {
        var result = transactionService.getTransactionByReference(reference);
        AppSuccessResponse<TransactionResponse> successResponse = new AppSuccessResponse<>(UtilityService.getCurrentTimeStamp(),
                ResponseStatusCode.OK, "Successful", new TransactionResponse(result));
        return new ResponseEntity<>(successResponse, HttpStatus.OK);
    }
}
