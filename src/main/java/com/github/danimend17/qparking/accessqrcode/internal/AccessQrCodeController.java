package com.github.danimend17.qparking.accessqrcode.internal;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "access-qr-codes")
@RequiredArgsConstructor
class AccessQrCodeController {

    private final AccessQrCodeGeneratorService accessQrCodeGeneratorService;

    @PostMapping(path = "generate")
    public ResponseEntity<byte[]> generateAccessQrCode() {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(accessQrCodeGeneratorService.generateAccessQrCode());
    }

    @DeleteMapping(path = "delete")
    public ResponseEntity<?> deleteAccessQrCode() {
        accessQrCodeGeneratorService.deleteAccessQrCode();
        return ResponseEntity.noContent().build();
    }

}
