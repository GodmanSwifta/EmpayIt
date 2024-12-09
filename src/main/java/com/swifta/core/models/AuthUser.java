package com.swifta.core.models;

import com.swifta.core.enums.UserType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"password"})
@Entity
@Table(name = "auth_users", indexes = {
        @Index(name = "index_userId", columnList = "id"),
        @Index(name = "index_email", columnList = "email")
})
public class AuthUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String userId;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
    private String password;
    private String profileUrl;
    private int isMale;
    private int resetPassword;
    private boolean active;
    private boolean deleted;
    private boolean verified;
    private Timestamp lastLogin;

    @Column(name = "cloudinary_public_id")
    private String publicId;

    @OneToOne(mappedBy = "authUser")
    private AdminUser adminUser;

    @OneToOne(mappedBy = "authUser")
    private MerchantUser merchantUser;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "created_at", nullable = false, updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;

    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @Column(name = "updated_at")
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Transient
    private UserType loggedInUserType;

    public SharedUserDetails getUser(UserType userType) {
        if (UserType.ADMIN.equals(userType)) {
            return adminUser;
        }
        if (UserType.MERCHANT.equals(userType)) {
            return merchantUser;
        }

        throw new IllegalStateException("Unexpected value: " + userType);
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

}
