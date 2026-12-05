package com.github.danimend17.qparking.accessqrcode.internal;

public class AccessQrCodeNotFoundException extends RuntimeException {
    public AccessQrCodeNotFoundException(Long userId) {
        super("User with id: " + userId + " does not have an active access qr code");
    }
}
