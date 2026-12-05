package com.github.danimend17.qparking.accessqrcode.internal;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccessQrCodeRepository extends JpaRepository<AccessQrCode, Long> {

    Optional<AccessQrCode> findByUserId(Long userId);

}
