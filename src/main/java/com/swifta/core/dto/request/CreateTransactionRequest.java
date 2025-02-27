package com.swifta.core.dto.request;

import com.swifta.core.enums.BuyerType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateTransactionRequest {

    @NotEmpty(message = "Event Id is required")
    private String eventId;
    @NotEmpty(message = "Buyer Id is required")
    private String buyerId;
    @Min(value = 1)
    private int ticketCount;
    @NotNull
    private BuyerType type;
    @NotEmpty(message = "Bouquet Id is required")
    private String bouquetId;
    private String agentCustomerMsisdn;
}
