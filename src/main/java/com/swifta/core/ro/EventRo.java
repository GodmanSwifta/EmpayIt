package com.swifta.core.ro;

import com.swifta.core.dto.TicketConfigDto;
import com.swifta.core.models.Event;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EventRo {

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

    private List<TicketConfigRo> ticketConfigRoList;



//    private Timestamp time;
//
//    private LocalDateTime createdAt;
//
//    private LocalDateTime updatedAt;

}
