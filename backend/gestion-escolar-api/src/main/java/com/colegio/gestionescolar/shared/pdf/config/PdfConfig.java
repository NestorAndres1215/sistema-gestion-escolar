
package com.colegio.gestionescolar.shared.pdf.config;

import org.openpdf.text.Font;
import org.openpdf.text.pdf.BaseFont;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
public class PdfConfig {

    @Bean
    public BaseFont regularBaseFont() throws IOException {
        return BaseFont.createFont(
                BaseFont.HELVETICA,
                BaseFont.WINANSI,
                BaseFont.NOT_EMBEDDED
        );
    }

    @Bean
    public BaseFont boldBaseFont() throws IOException {
        return BaseFont.createFont(
                BaseFont.HELVETICA_BOLD,
                BaseFont.WINANSI,
                BaseFont.NOT_EMBEDDED
        );
    }

    @Bean
    public Font titleFont(BaseFont boldBaseFont) {
        return new Font(boldBaseFont, 18, Font.BOLD);
    }

    @Bean
    public Font subtitleFont(BaseFont boldBaseFont) {
        return new Font(boldBaseFont, 12, Font.BOLD);
    }

    @Bean
    public Font normalFont(BaseFont regularBaseFont) {
        return new Font(regularBaseFont, 10, Font.NORMAL);
    }

    @Bean
    public Font smallFont(BaseFont regularBaseFont) {
        return new Font(regularBaseFont, 8, Font.NORMAL);
    }
}
