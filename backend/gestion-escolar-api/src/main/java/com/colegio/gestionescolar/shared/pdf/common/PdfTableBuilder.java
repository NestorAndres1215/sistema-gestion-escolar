package com.colegio.gestionescolar.shared.pdf.common;

import com.colegio.gestionescolar.shared.pdf.constants.PdfConstants;
import org.openpdf.text.Element;
import org.openpdf.text.Font;
import org.openpdf.text.Phrase;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.awt.Color;

@Component
@RequiredArgsConstructor
public class PdfTableBuilder {

    private final PdfStyles pdfStyles;

    public PdfPTable createTable(int columns, float... columnWidths) {
        PdfPTable table = new PdfPTable(columns);

        table.setWidthPercentage(100);
        table.setSpacingBefore(PdfConstants.SPACING_MEDIUM);
        table.setSpacingAfter(PdfConstants.SPACING_MEDIUM);

        if (columnWidths.length > 0) {
            try {
                table.setWidths(columnWidths);
            } catch (Exception exception) {
                throw new IllegalArgumentException(
                        "No se pudieron configurar los anchos de las columnas",
                        exception
                );
            }
        }

        return table;
    }

    public void addHeader(PdfPTable table, String text) {
        PdfPCell cell = createCell(
                text,
                pdfStyles.tableHeader(),
                PdfConstants.PRIMARY_COLOR,
                Element.ALIGN_CENTER
        );

        cell.setPadding(8f);
        table.addCell(cell);
    }

    public void addCell(PdfPTable table, String text) {
        PdfPCell cell = createCell(
                text,
                pdfStyles.normal(),
                PdfConstants.WHITE,
                Element.ALIGN_LEFT
        );

        cell.setPadding(7f);
        table.addCell(cell);
    }

    public void addCenteredCell(PdfPTable table, String text) {
        PdfPCell cell = createCell(
                text,
                pdfStyles.normal(),
                PdfConstants.WHITE,
                Element.ALIGN_CENTER
        );

        cell.setPadding(7f);
        table.addCell(cell);
    }

    public void addRightCell(PdfPTable table, String text) {
        PdfPCell cell = createCell(
                text,
                pdfStyles.normal(),
                PdfConstants.WHITE,
                Element.ALIGN_RIGHT
        );

        cell.setPadding(7f);
        table.addCell(cell);
    }

    public void addTotalCell(PdfPTable table, String text) {
        PdfPCell cell = createCell(
                text,
                pdfStyles.boldText(),
                PdfConstants.LIGHT_GRAY,
                Element.ALIGN_RIGHT
        );

        cell.setPadding(8f);
        table.addCell(cell);
    }

    private PdfPCell createCell(
            String text,
            Font font,
            Color background,
            int alignment
    ) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));

        cell.setBackgroundColor(background);
        cell.setHorizontalAlignment(alignment);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        cell.setBorderColor(PdfConstants.BORDER_COLOR);

        return cell;
    }
}