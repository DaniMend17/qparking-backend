package com.github.danimend17.qparking.parking.internal.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "parking_schedules")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ParkingSchedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long parkingScheduleId;

    @Enumerated(EnumType.STRING)
    @Column(length = 10, nullable = false)
    private DayOfWeek weekday;

    @Column(nullable = false)
    private Boolean isOpen;

    private LocalTime openingTime;

    private LocalTime closingTime;

    @ManyToOne
    @JoinColumn(name = "parking_id")
    @ToString.Exclude
    private Parking parking;

    public boolean isWithinRange(LocalDateTime dateTime) {
        if (weekday == null || dateTime == null || openingTime == null || closingTime == null) {
            return false;
        }
        final LocalTime time = dateTime.toLocalTime();
        return dateTime.getDayOfWeek() == this.weekday &&
                this.isOpen &&
                !time.isBefore(openingTime) &&
                !time.isAfter(closingTime);
    }

}
