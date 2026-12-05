package com.github.danimend17.qparking.accessqrcode.internal;

import com.github.danimend17.qparking.accessqrcode.AccessQrCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "access-qr-code")
@RequiredArgsConstructor
class AccessQrCodeController {

    private final AccessQrCodeService accessQrCodeService;

    @PostMapping
    public ResponseEntity<byte[]> generateAccessQrCode() {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accessQrCodeService.generateAccessQrCode());
    }

    @DeleteMapping
    public ResponseEntity<?> deleteAccessQrCode() {
        accessQrCodeService.deleteAccessQrCode();
        return ResponseEntity.noContent().build();
    }

}
