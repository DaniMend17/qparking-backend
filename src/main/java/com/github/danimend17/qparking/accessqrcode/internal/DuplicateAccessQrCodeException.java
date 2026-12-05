package com.github.danimend17.qparking.accessqrcode.internal;

public class DuplicateAccessQrCodeException extends RuntimeException {
    public DuplicateAccessQrCodeException(Long userId) {
        super("The user with id: " + userId + " already has an active access QR code");
    }
}
