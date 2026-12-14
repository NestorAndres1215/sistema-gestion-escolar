package com.colegio.gestionescolar.shared.pdf.constants;

import org.openpdf.text.PageSize;
import org.openpdf.text.Rectangle;

import java.awt.Color;

public final class PdfConstants {

    private PdfConstants() {
    }

    // Tamaños de página
    public static final Rectangle PAGE_SIZE = PageSize.A4;
    public static final Rectangle PAGE_SIZE_LANDSCAPE = PageSize.A4.rotate();

    // Márgenes del documento
    public static final float MARGIN_LEFT = 40f;
    public static final float MARGIN_RIGHT = 40f;
    public static final float MARGIN_TOP = 45f;
    public static final float MARGIN_BOTTOM = 45f;

    // Colores principales
    public static final Color PRIMARY_COLOR   = new Color(26, 58, 107);    // #1A3A6B azul marino (encabezado, títulos)
    public static final Color ACCENT_COLOR    = new Color(245, 166, 35);   // #F5A623 dorado (franjas, botón, bordes de acento)
    public static final Color SECONDARY_COLOR = new Color(90, 109, 140);   // #5A6D8C gris azulado (texto de párrafos, pie)
    public static final Color TEXT_COLOR      = new Color(26, 58, 107);    // #1A3A6B texto destacado
    public static final Color LIGHT_GRAY      = new Color(244, 246, 250);  // #F4F6FA fondo claro (cajas, fondo de página)
    public static final Color BORDER_COLOR    = new Color(208, 215, 232);  // #D0D7E8 bordes y líneas divisorias
    public static final Color WHITE           = Color.WHITE;               // #FFFFFF fondo de tarjeta y texto sobre azul
    public static final Color BLACK           = Color.BLACK;

    // Espaciados
    public static final float SPACING_SMALL = 5f;
    public static final float SPACING_MEDIUM = 10f;
    public static final float SPACING_LARGE = 20f;

    // Formato monetario
    public static final String DEFAULT_CURRENCY = "PEN";
    public static final String DEFAULT_LOCALE = "es-PE";
}