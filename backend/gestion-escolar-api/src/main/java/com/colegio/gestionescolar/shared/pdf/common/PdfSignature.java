package com.colegio.gestionescolar.shared.pdf.common;


import org.openpdf.text.Document;
import org.openpdf.text.Element;
import org.openpdf.text.Paragraph;
import org.openpdf.text.pdf.PdfPCell;
import org.openpdf.text.pdf.PdfPTable;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PdfSignature {

    private final PdfStyles pdfStyles;

    public void addSignature(
            Document document,
            String fullName,
            String position,
            String documentNumber
    ) {

        PdfPTable signatureTable = new PdfPTable(1);
        signatureTable.setWidthPercentage(45);
        signatureTable.setHorizontalAlignment(Element.ALIGN_CENTER);
        signatureTable.setSpacingBefore(45f);

        PdfPCell signatureCell = new PdfPCell();
        signatureCell.setBorder(PdfPCell.NO_BORDER);
        signatureCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        signatureCell.setPaddingTop(30f);

        Paragraph signatureLine = new Paragraph(
                "________________________________",
                pdfStyles.normal()
        );

        signatureLine.setAlignment(Element.ALIGN_CENTER);
        signatureCell.addElement(signatureLine);

        Paragraph name = new Paragraph(fullName, pdfStyles.boldText());
        name.setAlignment(Element.ALIGN_CENTER);
        signatureCell.addElement(name);

        Paragraph job = new Paragraph(position, pdfStyles.small());
        job.setAlignment(Element.ALIGN_CENTER);
        signatureCell.addElement(job);

        Paragraph dni = new Paragraph(
                "DNI: " + documentNumber,
                pdfStyles.small()
        );

        dni.setAlignment(Element.ALIGN_CENTER);
        signatureCell.addElement(dni);

        signatureTable.addCell(signatureCell);

        document.add(signatureTable);
    }

    public void addDualSignature(
            Document document,
            String firstName,
            String firstPosition,
            String firstDocumentNumber,
            String secondName,
            String secondPosition,
            String secondDocumentNumber
    ) throws Exception {

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1f, 1f});
        table.setSpacingBefore(45f);

        addSignatureCell(table, firstName, firstPosition, firstDocumentNumber);
        addSignatureCell(table, secondName, secondPosition, secondDocumentNumber);

        document.add(table);
    }

    private void addSignatureCell(
            PdfPTable table,
            String fullName,
            String position,
            String documentNumber
    ) {

        PdfPCell cell = new PdfPCell();
        cell.setBorder(PdfPCell.NO_BORDER);
        cell.setPaddingTop(30f);

        Paragraph line = new Paragraph(
                "________________________________",
                pdfStyles.normal()
        );

        line.setAlignment(Element.ALIGN_CENTER);
        cell.addElement(line);

        Paragraph name = new Paragraph(fullName, pdfStyles.boldText());
        name.setAlignment(Element.ALIGN_CENTER);
        cell.addElement(name);

        Paragraph job = new Paragraph(position, pdfStyles.small());
        job.setAlignment(Element.ALIGN_CENTER);
        cell.addElement(job);

        Paragraph dni = new Paragraph(
                "DNI: " + documentNumber,
                pdfStyles.small()
        );

        dni.setAlignment(Element.ALIGN_CENTER);
        cell.addElement(dni);

        table.addCell(cell);
    }
}