package com.colegio.gestionescolar.shared.pdf.common;

import com.colegio.gestionescolar.shared.pdf.constants.PdfConstants;
import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.Phrase;
import org.openpdf.text.pdf.BaseFont;
import org.openpdf.text.pdf.ColumnText;
import org.openpdf.text.pdf.PdfContentByte;
import org.openpdf.text.pdf.PdfPageEventHelper;
import org.openpdf.text.pdf.PdfTemplate;
import org.openpdf.text.pdf.PdfWriter;
import lombok.RequiredArgsConstructor;

import java.awt.Color;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
public class PdfHeaderFooter extends PdfPageEventHelper {

    private static final Color ACCENT_COLOR = new Color(0x1F, 0x3A, 0x5F);
    private static final Color MUTED_COLOR = new Color(0x6B, 0x72, 0x80);
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private static final float HEADER_TEXT_OFFSET = 24f;
    private static final float HEADER_LINE_OFFSET = 14f;
    private static final float FOOTER_LINE_OFFSET = 14f;
    private static final float FOOTER_TEXT_OFFSET = 28f;
    private static final float FOOTER_FONT_SIZE = 8f;
    private static final float TOTAL_TEMPLATE_WIDTH = 16f;

    private final PdfStyles pdfStyles;
    private final String companyName;
    private final String documentTitle;

    private final String generatedAt = LocalDateTime.now().format(DATE_FORMAT);

    private PdfTemplate totalPagesTemplate;
    private BaseFont footerBaseFont;

    @Override
    public void onOpenDocument(PdfWriter writer, Document document) {
        totalPagesTemplate = writer.getDirectContent()
                .createTemplate(TOTAL_TEMPLATE_WIDTH, FOOTER_FONT_SIZE + 4);
        try {
            footerBaseFont = BaseFont.createFont(
                    BaseFont.HELVETICA,
                    BaseFont.WINANSI,
                    BaseFont.NOT_EMBEDDED
            );
        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudo cargar la fuente del pie de página", e
            );
        }
    }

    @Override
    public void onEndPage(PdfWriter writer, Document document) {
        PdfContentByte canvas = writer.getDirectContent();

        drawHeader(canvas, document);
        drawFooter(canvas, writer, document);
    }

    @Override
    public void onCloseDocument(PdfWriter writer, Document document) {
        totalPagesTemplate.beginText();
        totalPagesTemplate.setFontAndSize(footerBaseFont, FOOTER_FONT_SIZE);
        totalPagesTemplate.setColorFill(MUTED_COLOR);
        totalPagesTemplate.setTextMatrix(0, 0);
        totalPagesTemplate.showText(String.valueOf(writer.getPageNumber() - 1));
        totalPagesTemplate.endText();
    }

    private void drawHeader(PdfContentByte canvas, Document document) {

        Font companyFont = new Font(pdfStyles.subtitle());
        companyFont.setStyle(Font.BOLD);
        companyFont.setColor(ACCENT_COLOR);

        Font titleFont = new Font(pdfStyles.small());
        titleFont.setColor(MUTED_COLOR);

        float textY = document.top() + HEADER_TEXT_OFFSET;
        float lineY = document.top() + HEADER_LINE_OFFSET;

        ColumnText.showTextAligned(
                canvas, Element.ALIGN_LEFT,
                new Phrase(companyName, companyFont),
                document.left(), textY, 0);

        ColumnText.showTextAligned(
                canvas, Element.ALIGN_RIGHT,
                new Phrase(documentTitle, titleFont),
                document.right(), textY, 0);

        canvas.saveState();

        canvas.setColorStroke(PdfConstants.BORDER_COLOR);
        canvas.setLineWidth(0.5f);
        canvas.moveTo(document.left(), lineY);
        canvas.lineTo(document.right(), lineY);
        canvas.stroke();

        canvas.setColorStroke(ACCENT_COLOR);
        canvas.setLineWidth(2f);
        canvas.moveTo(document.left(), lineY);
        canvas.lineTo(document.left() + 60, lineY);
        canvas.stroke();

        canvas.restoreState();
    }

    private void drawFooter(PdfContentByte canvas, PdfWriter writer, Document document) {

        Font footerFont = new Font(pdfStyles.small());
        footerFont.setColor(MUTED_COLOR);

        float lineY = document.bottom() - FOOTER_LINE_OFFSET;
        float textY = document.bottom() - FOOTER_TEXT_OFFSET;

        canvas.saveState();
        canvas.setColorStroke(PdfConstants.BORDER_COLOR);
        canvas.setLineWidth(0.5f);
        canvas.moveTo(document.left(), lineY);
        canvas.lineTo(document.right(), lineY);
        canvas.stroke();
        canvas.restoreState();

        ColumnText.showTextAligned(
                canvas, Element.ALIGN_LEFT,
                new Phrase("Documento generado electrónicamente · " + generatedAt, footerFont),
                document.left(), textY, 0);

        float totalX = document.right() - TOTAL_TEMPLATE_WIDTH;

        ColumnText.showTextAligned(
                canvas, Element.ALIGN_RIGHT,
                new Phrase("Página " + writer.getPageNumber() + " de ", footerFont),
                totalX, textY, 0);

        canvas.addTemplate(totalPagesTemplate, totalX, textY);
    }
}