package com.github.danimend17.qparking.accessqrcode;

public interface AccessQrCodeService {

    byte[] generateAccessQrCode();

    void deleteAccessQrCode();

}
