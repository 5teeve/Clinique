package com.clinique.qr_worker.generator;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageConfig;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

@Component
public class QrCodeGenerator {

    private static final int SIZE = 512;
    private static final int MARGIN = 2;
    private static final int BLACK = 0xFF000000;
    private static final int WHITE = 0xFFFFFFFF;

    private final Path cdnBaseDir;

    public QrCodeGenerator(@Value("${cdn.base.dir}") String cdnBaseDir) {
        this.cdnBaseDir = Path.of(cdnBaseDir);
    }

    public Path generate(int patientId, String contenu) throws IOException, WriterException {
        if (patientId <= 0) {
            throw new IllegalArgumentException("L'identifiant du patient doit être positif.");
        }
        if (contenu == null || contenu.isBlank()) {
            throw new IllegalArgumentException("Le contenu du QR code est obligatoire.");
        }

        Path file = cdnBaseDir
                .resolve("patient")
                .resolve(String.valueOf(patientId))
                .resolve("qrcode")
                .resolve(patientId + "-qrcode.jpeg");
        Files.createDirectories(file.getParent());

        Map<EncodeHintType, Object> hints = Map.of(
                EncodeHintType.CHARACTER_SET, "UTF-8",
                EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.M,
                EncodeHintType.MARGIN, MARGIN);
        BitMatrix matrix = new MultiFormatWriter().encode(
                contenu, BarcodeFormat.QR_CODE, SIZE, SIZE, hints);

        MatrixToImageWriter.writeToPath(
                matrix, "JPEG", file, new MatrixToImageConfig(BLACK, WHITE));
        return file;
    }
}
