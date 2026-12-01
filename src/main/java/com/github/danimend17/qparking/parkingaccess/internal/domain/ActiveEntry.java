package com.github.danimend17.qparking.parkingaccess.internal.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "active_parking_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActiveEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "active_parking_entry_id")
    private Long activeEntryId;

    @Column(name = "parking_access_reader_id", nullable = false)
    private Long readerId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime scanTime;

    @PrePersist
    public void prePersist() {
        scanTime = LocalDateTime.now();
    }

}
