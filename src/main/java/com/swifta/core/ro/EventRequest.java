package com.swifta.core.ro;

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

    private long id;

//    private String eventId;

    private String name;
    private String type;
    private String merchantId;
    private String date;

    private String location;

//    private String createdBy;
//    private boolean active;

    private int numberOfTicket;

    private List<TicketBouquetRequest> ticketBouquetRequestList;



//    private Timestamp time;
//
//    private LocalDateTime createdAt;
//
//    private LocalDateTime updatedAt;

}
