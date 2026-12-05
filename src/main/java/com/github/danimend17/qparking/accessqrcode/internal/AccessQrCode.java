package com.github.danimend17.qparking.accessqrcode.internal;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "access_qr_codes")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PROTECTED)
@Builder(access = AccessLevel.PROTECTED)
public class AccessQrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accessQrCodeId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private UUID accessUuid;

    @Column(nullable = false)
    private Boolean isActive;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        if (isActive == null) isActive = true;
        if (createdAt == null) createdAt = LocalDateTime.now();
    }

    public static AccessQrCode of(Long userId, UUID accessUuid) {
        return AccessQrCode.builder()
                .userId(userId)
                .accessUuid(accessUuid)
                .build();
    }
}
