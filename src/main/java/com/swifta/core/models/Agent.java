package com.swifta.core.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Getter
@Setter
//@SuperBuilder
@Entity
@Table(name = "agents")
@AllArgsConstructor
@NoArgsConstructor
public class Agent extends Client {
    @ManyToOne
    @JoinColumn(name = "created_by", nullable = true)
    private AdminUser createdBy;
}
