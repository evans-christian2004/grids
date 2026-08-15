package com.grids.user;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, unique = true)
    private UUID id;

    @Column(name = "auth_provider_id", unique = true)
    private String authProviderID;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "username", length = 50, unique = true)
    private String username;

    @Column(name = "display_name", length = 32, nullable = false)
    private String displayName;

    @Column(name = "email", nullable = false, unique = true, length = 254)
    private String email;

//   @Column(name = "phone_number", length = 20, unique = true)
//    private String phoneNumber;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "is_verified", nullable = false)
    private boolean isVerified;
}
