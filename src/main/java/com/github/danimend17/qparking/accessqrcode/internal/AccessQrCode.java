package com.github.danimend17.qparking.accessqrcode.internal;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "access_qr_codes")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class AccessQrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accessQrCodeId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private UUID accessUuid;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) createdAt = LocalDateTime.now();
    }
}
