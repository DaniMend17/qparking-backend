package com.github.danimend17.qparking.parkingroleapplication.internal.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "parking_role_applications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingRoleApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "parking_role_application_id")
    private Long applicationId;

    @Column(nullable = false)
    private Long parkingId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long parkingRoleId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleApplicationStatus applicationStatus;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
        if (updatedAt == null) updatedAt = LocalDateTime.now();
        applicationStatus = RoleApplicationStatus.PENDING;
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public void approveRoleApplication() {
        this.applicationStatus = RoleApplicationStatus.ACCEPTED;
    }

    public void denyRoleApplication() {
        this.applicationStatus = RoleApplicationStatus.DENIED;
    }


}
