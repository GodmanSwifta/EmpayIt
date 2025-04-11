package com.swifta.core.ro;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EventRequest {

    @NotEmpty(message = "Name is Required")
    private String name;
    @NotEmpty(message = "Type is Required")
    private String type;
    @NotEmpty(message = "MerchantId is Required")
    private String merchantId;
    @NotEmpty(message = "Date is Required")
    private String date;

    @NotEmpty(message = "Location is Required")
    private String location;
    @NotEmpty(message = "Number of Ticket is Required")
    private int numberOfTicket;

    private List<TicketBouquetRequest> ticketBouquetRequestList;

}
