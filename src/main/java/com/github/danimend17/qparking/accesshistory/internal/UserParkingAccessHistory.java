package com.github.danimend17.qparking.accesshistory.internal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_parking_accesses_history")
@Getter
@Setter
public class UserParkingAccessHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_parking_access_history_id")
    private Long accessHistoryId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long parkingTransactionId;

    @Column(length = 75, nullable = false)
    private String parkingEntryName;

    @Column(length = 75, nullable = false)
    private String parkingExitName;

    @Column(nullable = false, updatable = false)
    private LocalDateTime firstScanTime;

    @Column(nullable = false, updatable = false)
    private LocalDateTime lastScanTime;

    @Column(nullable = false, updatable = false)
    private Integer accessDuration;

    @Column(nullable = false, updatable = false)
    private LocalDateTime registeredAt;

    @PrePersist
    public void prePersist() {
        if (registeredAt == null) registeredAt = LocalDateTime.now();
    }

}
