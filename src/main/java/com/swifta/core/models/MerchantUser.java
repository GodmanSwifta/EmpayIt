package com.swifta.core.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.swifta.core.enums.UserType;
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
@SuperBuilder
@Entity
@Table(name = "merchant_users", indexes = {
        @Index(name = "index_merchUserId", columnList = "id")
})
@AllArgsConstructor
@NoArgsConstructor
public class MerchantUser implements SharedUserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(unique = true, nullable = false)
    private String userId;

    private String creator;
    private boolean active;
    private boolean owner;
    private int deleted;

    private Timestamp lastLogin;

    private String token;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime tokenSentAt;

    @OneToOne
    @JoinColumn(name = "auth_user_id")
    private AuthUser authUser;

    @ManyToOne
    @JoinColumn(name = "merchantc_id")
    private Merchant merchant;

    @ManyToOne
    @JoinColumn(name = "role_id")
    @JsonBackReference
    private Role role;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Override
    public String getEntityId() {
        return userId;
    }

    @Override
    public UserType getUserType() {
        return UserType.MERCHANT;
    }

    @Override
    public String getPassword() {
        return authUser.getPassword();
    }

    @Override
    public boolean isActive() {
        return authUser.isActive();
    }
}
