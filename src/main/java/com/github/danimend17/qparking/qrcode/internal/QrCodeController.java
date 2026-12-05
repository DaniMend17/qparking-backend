package com.github.danimend17.qparking.qrcode.internal;

import com.github.danimend17.qparking.qrcode.QrCodeService;
import com.google.zxing.WriterException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping(path = "qr-code")
@RequiredArgsConstructor
class QrCodeController {

    private final QrCodeService qrCodeService;

    @GetMapping(path = "generate", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> generateQrCode(@RequestParam String text) throws IOException, WriterException {
        byte[] code = qrCodeService.generateQrCode(text);
        return ResponseEntity.ok(code);
    }

}
