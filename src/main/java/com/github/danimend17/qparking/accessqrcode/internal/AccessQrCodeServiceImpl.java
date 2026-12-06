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
        final UUID accessUuid = UUID.randomUUID();
        final LocalTime now = LocalTime.now();

        AccessQrCode accessQrCode = accessQrCodeRepository.findByUserId(userId)
                .orElseGet(() -> AccessQrCode.of(userId, accessUuid));

        if (accessQrCode.isActive(now)) throw new DuplicateAccessQrCodeException(userId);
        if (accessQrCode.isExpired(now)) accessQrCode.updateAccessQrCode(accessUuid);

        AccessQrCode save = accessQrCodeRepository.save(accessQrCode);
        return qrCodeService.generateQrCode(accessUuid.toString());
    }

    @Override
    public void deleteAccessQrCode() {
        final long userId = currentUserProvider.getUserId();
        final AccessQrCode accessQrCode = accessQrCodeRepository.findByUserId(userId)
                .orElseThrow(() -> new AccessQrCodeNotFoundException(userId));
        accessQrCodeRepository.delete(accessQrCode);
    }
}
