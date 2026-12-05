package com.github.danimend17.qparking.qrcode;

public class QrCodeGeneratorException extends RuntimeException {
    public QrCodeGeneratorException() {
        super("Unable to generate the QR code due to an internal server error");
    }
}
