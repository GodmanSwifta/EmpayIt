package com.swifta.core.dto;

//import ch.qos.logback.core.net.server.Client;

import com.swifta.core.models.Client;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@MappedSuperclass
public class ClientDto {

    private long id;

    private String userId;

    private String phone;
    private boolean active;
    private int deleted;

    private Timestamp lastLogin;

    private String token;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime tokenSentAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime createdAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime updatedAt;

//    public ClientDto toClientDto (Client client) {
//        this.id = client.getId();
//        this.userId = client.getUserId();
//        this.phone = client.getPhone();
//        this.active = client.isActive();
//        this.deleted = client.getDeleted();
//        this.token = client.getToken();
//        return this;
//    }

    public ClientDto(Client client) {
        this.id = client.getId();
        this.userId = client.getUserId();
        this.phone = client.getPhone();
        this.active = client.isActive();
        this.deleted = client.getDeleted();
        this.token = client.getToken();
    }

    public Client toClient(ClientDto clientDto) {
        Client client = new Client();
        client.setId(clientDto.getId());
        client.setUserId(clientDto.getUserId());
        client.setPhone(clientDto.getPhone());
        client.setActive(clientDto.isActive());
        client.setDeleted(clientDto.getDeleted());
        client.setToken(clientDto.getToken());
        return client;
    }

}
