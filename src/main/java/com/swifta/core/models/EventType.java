package com.swifta.core.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@Entity
@Table(name = "event-types")
@AllArgsConstructor
@NoArgsConstructor
public class EventType{
    private Long id;
    private String name;

}
