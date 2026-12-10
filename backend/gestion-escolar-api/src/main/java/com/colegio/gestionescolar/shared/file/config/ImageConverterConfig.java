
package com.colegio.gestionescolar.shared.file.config;

import com.colegio.gestionescolar.shared.exception.general.InternalServerException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.imageio.ImageIO;
import javax.imageio.ImageWriter;
import java.util.Iterator;

@Configuration
public class ImageConverterConfig {

    @Bean
    public ImageWriter webpImageWriter() {

        Iterator<ImageWriter> writers =
                ImageIO.getImageWritersByMIMEType("image/webp");

        if (!writers.hasNext()) {
            throw new InternalServerException(
                    "No se encontró un codificador WebP. Verifica la dependencia."
            );
        }

        return writers.next();
    }
}
