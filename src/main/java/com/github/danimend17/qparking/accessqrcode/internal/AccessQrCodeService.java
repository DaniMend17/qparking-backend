package com.github.danimend17.qparking.accessqrcode.internal;

public interface AccessQrCodeService {

    byte[] generateAccessQrCode();

    void deleteAccessQrCode();

}
