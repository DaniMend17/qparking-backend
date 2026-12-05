package com.github.danimend17.qparking.qrcode.internal;

import com.github.danimend17.qparking.qrcode.QrCodeRequest;
import com.github.danimend17.qparking.qrcode.QrCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "qr-code")
@RequiredArgsConstructor
class QrCodeController {

    private final QrCodeService qrCodeService;

    @PostMapping(path = "generate", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> generateQrCode(@Valid @RequestBody QrCodeRequest request) {
        byte[] code = qrCodeService.generateQrCode(request.uuidCode());
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(code);
    }

}
