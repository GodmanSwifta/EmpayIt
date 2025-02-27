package com.swifta.core.dto.filters;

import com.swifta.core.enums.PaymentStatus;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionFilter {
    @Parameter(description = "Merchant ID")
    private String merchantId;
    @Parameter(description = "Bulk buy")
    private Boolean bulkBuy;
    @Parameter(description = "Customer name")
    private String customerName;
    @Parameter(description = "Payment Status")
    private PaymentStatus paymentStatus;
    @Parameter(description = "From date when filtering by date")
    private List<String> transactionIds;


    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Parameter(description = "From date when filtering by date", example = "2024-01-01")
    private LocalDate from;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Parameter(description = "To date when filtering by date", example = "2024-01-02")
    private LocalDate to;
}
