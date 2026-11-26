package com.github.danimend17.qparking.parkingrole.internal.specialuser;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "parking_users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parkingUserId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long parkingId;

    @Column(nullable = false)
    private Long parkingRoleId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (updatedAt == null) updatedAt = LocalDateTime.now();
    }

}
