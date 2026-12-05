package com.github.danimend17.qparking.qrcode.internal;

import com.google.zxing.WriterException;

import java.io.IOException;

public interface QrCodeService {

    byte[] generateQrCode(String text) throws WriterException, IOException;

}
