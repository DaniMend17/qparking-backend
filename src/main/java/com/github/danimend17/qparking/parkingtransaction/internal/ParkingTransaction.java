package com.github.danimend17.qparking.parkingtransaction.internal;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "parking_transactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ParkingTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "parking_transaction_id")
    private Long transactionId;

    @Column(nullable = false)
    private Long parkingId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private BigDecimal transactionValue;

    @Column(nullable = false, updatable = false)
    private LocalDateTime registeredAt;

    @PrePersist
    public void prePersist() {
        if (registeredAt == null) registeredAt = LocalDateTime.now();
    }

}
