package com.colegio.gestionescolar.shared.pdf.common;

import com.colegio.gestionescolar.shared.pdf.constants.PdfConstants;
import org.openpdf.text.Font;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.awt.Color;

@Component
@RequiredArgsConstructor
public class PdfStyles {

    private final Font titleFont;
    private final Font subtitleFont;
    private final Font normalFont;
    private final Font smallFont;

    public Font title() {
        return createFont(titleFont, PdfConstants.PRIMARY_COLOR);
    }

    public Font subtitle() {
        return createFont(subtitleFont, PdfConstants.SECONDARY_COLOR);
    }

    public Font normal() {
        return createFont(normalFont, PdfConstants.TEXT_COLOR);
    }

    public Font small() {
        return createFont(smallFont, PdfConstants.SECONDARY_COLOR);
    }

    public Font whiteTitle() {
        return createFont(titleFont, PdfConstants.WHITE);
    }

    public Font tableHeader() {
        return createFont(subtitleFont, PdfConstants.WHITE);
    }

    public Font boldText() {
        return createFont(subtitleFont, PdfConstants.TEXT_COLOR);
    }

    public Font createFont(Font baseFont, Color color) {
        Font font = new Font(baseFont);
        font.setColor(color);
        return font;
    }
}