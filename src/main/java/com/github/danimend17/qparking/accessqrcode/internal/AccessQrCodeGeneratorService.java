package com.github.danimend17.qparking.accessqrcode.internal;

public interface AccessQrCodeGeneratorService {

    byte[] generateAccessQrCode();

    void deleteAccessQrCode();

}
