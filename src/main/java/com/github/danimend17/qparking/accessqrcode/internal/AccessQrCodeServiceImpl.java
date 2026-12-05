package com.github.danimend17.qparking.accessqrcode.internal;

import com.github.danimend17.qparking.accessqrcode.AccessQrCodeNotFoundException;
import com.github.danimend17.qparking.accessqrcode.AccessQrCodeService;
import com.github.danimend17.qparking.qrcode.QrCodeService;
import com.github.danimend17.qparking.shared.identity.CurrentUserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
class AccessQrCodeServiceImpl implements AccessQrCodeService {

    private final QrCodeService qrCodeService;
    private final CurrentUserProvider currentUserProvider;
    private final AccessQrCodeRepository accessQrCodeRepository;

    @Override
    public byte[] generateAccessQrCode() {
        final long userId = currentUserProvider.getUserId();
        accessQrCodeRepository.findByUserId(userId)
                .filter(accessQrCode -> LocalTime.now().isBefore(accessQrCode.getExpiresAt()))
                .ifPresent(accessQrCode -> {
                    throw new DuplicateAccessQrCodeException(userId);
                });
        final AccessQrCode savedAccessQrCode = accessQrCodeRepository.save(AccessQrCode.of(userId, UUID.randomUUID()));
        return qrCodeService.generateQrCode(savedAccessQrCode.getAccessQrCodeId().toString());
    }

    @Override
    public void deleteAccessQrCode() {
        final long userId = currentUserProvider.getUserId();
        final AccessQrCode accessQrCode = accessQrCodeRepository.findByUserId(userId)
                .orElseThrow(() -> new AccessQrCodeNotFoundException(userId));
        accessQrCodeRepository.delete(accessQrCode);
    }
}
