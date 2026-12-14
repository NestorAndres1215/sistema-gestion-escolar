package com.colegio.gestionescolar.shared.pdf.common;

import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.Phrase;
import org.openpdf.text.pdf.ColumnText;
import org.openpdf.text.pdf.PdfContentByte;
import org.openpdf.text.pdf.PdfPageEventHelper;
import org.openpdf.text.pdf.PdfWriter;
import org.openpdf.text.pdf.PdfGState;

import java.awt.Color;

public class PdfWatermark extends PdfPageEventHelper {

    private final String watermarkText;
    private final Color watermarkColor;
    private final float opacity;
    private final float rotation;

    public PdfWatermark(String watermarkText) {
        this(watermarkText, Color.LIGHT_GRAY, 0.25f, 45f);
    }

    public PdfWatermark(
            String watermarkText,
            Color watermarkColor,
            float opacity,
            float rotation
    ) {
        if (watermarkText == null || watermarkText.isBlank()) {
            throw new IllegalArgumentException(
                    "El texto de la marca de agua es obligatorio"
            );
        }

        if (opacity < 0f || opacity > 1f) {
            throw new IllegalArgumentException(
                    "La opacidad debe estar entre 0 y 1"
            );
        }

        this.watermarkText = watermarkText;
        this.watermarkColor = watermarkColor;
        this.opacity = opacity;
        this.rotation = rotation;
    }

    @Override
    public void onEndPage(PdfWriter writer, Document document) {

        PdfContentByte canvas = writer.getDirectContentUnder();

        canvas.saveState();

        canvas.setColorFill(watermarkColor);
        canvas.setGState(createGraphicsState());

        Font watermarkFont = new Font(
                Font.HELVETICA,
                55,
                Font.BOLD,
                watermarkColor
        );

        ColumnText.showTextAligned(
                canvas,
                Element.ALIGN_CENTER,
                new Phrase(watermarkText, watermarkFont),
                (document.left() + document.right()) / 2,
                (document.top() + document.bottom()) / 2,
                rotation
        );

        canvas.restoreState();
    }

    private PdfGState createGraphicsState() {
        PdfGState graphicsState = new PdfGState();
        graphicsState.setFillOpacity(opacity);

        return graphicsState;
    }
}