package com.clinique.qr_worker.messaging;

import com.clinique.qr_worker.generator.QrCodeGenerator;
import com.google.zxing.WriterException;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class QrListener {

    private final QrCodeGenerator qrCodeGenerator;

    public QrListener(QrCodeGenerator qrCodeGenerator) {
        this.qrCodeGenerator = qrCodeGenerator;
    }

    @RabbitListener(queues = RabbitConfig.QUEUE)
    public void recevoir(QrRequest request) throws IOException, WriterException {
        qrCodeGenerator.generate(request.getPatientId(), request.getContenu());
    }
}
