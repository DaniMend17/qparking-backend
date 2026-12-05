package com.github.danimend17.qparking.qrcode.internal;

import com.github.danimend17.qparking.qrcode.QrCodeGeneratorException;
import com.github.danimend17.qparking.qrcode.QrCodeService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

@Service
class QrCodeServiceImpl implements QrCodeService {

    private static final String DEFAULT_IMAGE_FORMAT = "png";

    @Override
    public byte[] generateQrCode(String text) {
        try {
            final QRCodeWriter qrCodeWriter = new QRCodeWriter();
            final BitMatrix bitMatrix = qrCodeWriter
                    .encode(text, BarcodeFormat.QR_CODE, 400, 400);
            final BufferedImage qrCodeImage = MatrixToImageWriter.toBufferedImage(bitMatrix);

            final ByteArrayOutputStream pngOutputStream = new ByteArrayOutputStream();
            ImageIO.write(qrCodeImage, DEFAULT_IMAGE_FORMAT, pngOutputStream);

            return pngOutputStream.toByteArray();
        } catch (Exception e) {
            throw new QrCodeGeneratorException();
        }
    }
}
