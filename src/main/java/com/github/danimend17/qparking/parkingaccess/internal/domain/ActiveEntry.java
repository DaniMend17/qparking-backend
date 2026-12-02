package com.github.danimend17.qparking.parkingaccess.internal.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "active_parking_entries")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(access = AccessLevel.PRIVATE)
public class ActiveEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "active_parking_entry_id")
    private Long activeEntryId;

    @Column(nullable = false)
    private Long parkingId;

    @Column(name = "parking_access_reader_id", nullable = false)
    private Long readerId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false, updatable = false)
    private LocalDateTime scanTime;

    public static ActiveEntry of(Long parkingId, Long readerId, Long userId, LocalDateTime scanTime) {
        return ActiveEntry.builder()
                .parkingId(parkingId)
                .readerId(readerId)
                .userId(userId)
                .scanTime(scanTime)
                .build();
    }

}
