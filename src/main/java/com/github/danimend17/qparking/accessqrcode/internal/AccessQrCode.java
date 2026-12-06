package com.github.danimend17.qparking.accessqrcode.internal;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalTime;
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
    private LocalTime createdAt;

    @Column(nullable = false)
    private LocalTime expiresAt;

    @PrePersist
    public void prePersist() {
        if (createdAt == null) createdAt = LocalTime.now();
        expiresAt = calculateExpirationTime(this.createdAt);
    }

    private LocalTime calculateExpirationTime(LocalTime createdAt) {
        return createdAt.plusSeconds(180);
    }

    public static AccessQrCode of(Long userId, UUID accessUuid) {
        return AccessQrCode.builder()
                .userId(userId)
                .accessUuid(accessUuid)
                .build();
    }

    public boolean isActive(LocalTime now) {
        return accessQrCodeId != null && expiresAt.isAfter(now);
    }

    public boolean isExpired(LocalTime now) {
        return accessQrCodeId != null && expiresAt.isBefore(now);
    }

    public void updateAccessQrCode(UUID accessUuid) {
        this.accessUuid = accessUuid;
        this.createdAt = LocalTime.now();
        this.expiresAt = calculateExpirationTime(this.createdAt);
    }
}
