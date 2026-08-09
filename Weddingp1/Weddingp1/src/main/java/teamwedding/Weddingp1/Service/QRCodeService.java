package teamwedding.Weddingp1.Service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.Base64;

@Service
public class QRCodeService {

    public String generateQRCode(
            String text
    ) {

        try {

            int width = 300;

            int height = 300;


            BitMatrix matrix =

                    new MultiFormatWriter()
                            .encode(
                                    text,
                                    BarcodeFormat.QR_CODE,
                                    width,
                                    height
                            );


            ByteArrayOutputStream outputStream =

                    new ByteArrayOutputStream();


            MatrixToImageWriter.writeToStream(

                    matrix,

                    "PNG",

                    outputStream

            );


            byte[] qrBytes =

                    outputStream.toByteArray();


            return

                    "data:image/png;base64," +

                            Base64.getEncoder()
                                    .encodeToString(
                                            qrBytes
                                    );


        } catch (Exception e) {

            throw new RuntimeException(

                    "QR Code generation failed",

                    e

            );
        }
    }
}