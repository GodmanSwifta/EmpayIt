package com.swifta.core.models;

import com.swifta.core.enums.BuyerType;
import com.swifta.core.enums.PaymentStatus;
import com.swifta.core.utils.HashMapConverter;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@Builder
@Entity
@Table(name = "transactions")
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String transactionId;
    private String reference;
    private String paymentReference;

    private BigDecimal fee;
    private BigDecimal amount;

    private boolean bulkBuy;
    private int ticketCount;
    private String bankName;
    private String description;
    private String customerName;
    private String paymentMethod;
    private String gatewayMessage;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;

    @Enumerated(EnumType.STRING)
    private BuyerType buyerType;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    @ManyToOne
    @JoinColumn(name = "merchant_id")
    private Merchant merchant;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "agent_id")
    private Agent agent;

    @ManyToOne
    @JoinColumn(name = "bouquet_id")
    private TicketBouquet bouquet;//Todo:Validate this

    @OneToOne
    @JoinColumn(name = "ticket_id")
    private Ticket ticket;


    @Column(columnDefinition = "TEXT")
    @Convert(converter = HashMapConverter.class)
    private Map<String, String> metadata;

    @Version
    private long version;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
