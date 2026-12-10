
package com.colegio.gestionescolar.shared.file.adapter;

import com.colegio.gestionescolar.shared.exception.file.FileStorageException;
import com.colegio.gestionescolar.shared.exception.file.UnsupportedMediaTypeException;
import com.colegio.gestionescolar.shared.file.port.ImageConverterPort;
import com.colegio.gestionescolar.shared.file.validator.ImageFormatValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;

@Component
@RequiredArgsConstructor
public class WebpImageConverterAdapter implements ImageConverterPort {

    private final ImageFormatValidator imageFormatValidator;

    @Override
    public byte[] convertToWebp(MultipartFile file, Integer quality) {

        imageFormatValidator.validate(file);

        try {
            BufferedImage image = readImage(file);
            ImageWriter writer = getWebpWriter();

            return convertImage(image, writer, quality);

        } catch (IOException exception) {
            throw new FileStorageException("No se pudo convertir la imagen a WebP.");
        }
    }

    /* Lee la imagen recibida. */
    private BufferedImage readImage(MultipartFile file) throws IOException {

        BufferedImage image = ImageIO.read(file.getInputStream());

        if (image == null) {
            throw new UnsupportedMediaTypeException("El archivo no contiene una imagen válida.");
        }

        return image;
    }

    /* Obtiene el codificador WebP. */
    private ImageWriter getWebpWriter() {

        Iterator<ImageWriter> writers =
                ImageIO.getImageWritersByMIMEType("image/webp");

        if (!writers.hasNext()) {
            throw new FileStorageException("No se encontró un codificador WebP.");
        }

        return writers.next();
    }

    /* Convierte la imagen a WebP. */
    private byte[] convertImage(
            BufferedImage image,
            ImageWriter writer,
            Integer quality
    ) throws IOException {

        try (ByteArrayOutputStream output = new ByteArrayOutputStream();
             MemoryCacheImageOutputStream imageOutput =
                     new MemoryCacheImageOutputStream(output)) {

            writer.setOutput(imageOutput);

            ImageWriteParam parameters = writer.getDefaultWriteParam();

            configureCompression(parameters, quality);

            writer.write(
                    null,
                    new IIOImage(image, null, null),
                    parameters
            );

            imageOutput.flush();

            return output.toByteArray();

        } finally {
            writer.dispose();
        }
    }

    /* Configura la calidad de compresión. */
    private void configureCompression(ImageWriteParam parameters, Integer quality) {

        if (parameters.canWriteCompressed()) {

            parameters.setCompressionMode(
                    ImageWriteParam.MODE_EXPLICIT
            );

            String[] compressionTypes = parameters.getCompressionTypes();

            if (compressionTypes != null && compressionTypes.length > 0) {
                parameters.setCompressionType(compressionTypes[0]);
            }

            parameters.setCompressionQuality(quality / 100.0f);
        }
    }

}
