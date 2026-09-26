package bo.edu.kity.reporte;

import java.awt.Color;
import java.io.FileOutputStream;
import java.net.URL;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.Prestamo;
import bo.edu.kity.modelo.Renovacion;
import bo.edu.kity.modelo.Usuario;

public class GeneradorRenovacion {

    private static final float PUNTOS_POR_CM =
            72f / 2.54f;

    private static final float ANCHO_HOJA =
            10f * PUNTOS_POR_CM;

    private static final float ALTO_HOJA =
            27f * PUNTOS_POR_CM;

    private static final Rectangle TAMANO_HOJA =
            new Rectangle(
                    ANCHO_HOJA,
                    ALTO_HOJA
            );

    private static final float MARGEN =
            8.5f;

    private static final Color COLOR_PRINCIPAL =
            new Color(35, 45, 65);

    private static final Color COLOR_SECUNDARIO =
            new Color(85, 95, 110);

    private static final Color COLOR_FONDO_CABECERA =
            new Color(238, 242, 247);

    private static final Color COLOR_FONDO_DESTACADO =
            new Color(230, 238, 247);

    private static final Color COLOR_BORDE =
            new Color(190, 198, 210);

    // =====================================================
    // GENERAR
    // =====================================================

    public boolean generar(
            Renovacion renovacion,
            Prestamo prestamo,
            Cliente cliente,
            Usuario usuario,
            String rutaArchivo
    ) {

        Document documento =
                new Document(
                        TAMANO_HOJA,
                        MARGEN,
                        MARGEN,
                        MARGEN,
                        MARGEN
                );

        try {

            PdfWriter.getInstance(
                    documento,
                    new FileOutputStream(
                            rutaArchivo
                    )
            );

            documento.open();

            DecimalFormat formatoMoneda =
                    new DecimalFormat(
                            "#,##0.00"
                    );

            DateTimeFormatter formatoFecha =
                    DateTimeFormatter.ofPattern(
                            "dd/MM/yyyy"
                    );

            double capitalPendiente =
                    redondear(
                            renovacion.getCapitalBase()
                    );

            double interesPagado =
                    redondear(
                            renovacion.getMontoInteres()
                    );

            double nuevoInteresPendiente =
                    redondear(
                            prestamo.getInteresPendiente()
                    );

            double nuevoTotalPendiente =
                    redondear(
                            capitalPendiente
                                    + nuevoInteresPendiente
                    );

            PdfPTable tablaHoja =
                    new PdfPTable(
                            1
                    );

            tablaHoja.setWidthPercentage(
                    100
            );

            float altoUtil =
                    ALTO_HOJA
                            - documento.topMargin()
                            - documento.bottomMargin();

            float altoCorte =
                    15f;

            float altoCopia =
                    (altoUtil - altoCorte)
                            / 2f;

            // =================================================
            // COPIA CLIENTE
            // =================================================

            PdfPCell copiaCliente =
                    crearCopiaRenovacion(
                            "COPIA CLIENTE",
                            renovacion,
                            prestamo,
                            cliente,
                            usuario,
                            capitalPendiente,
                            interesPagado,
                            nuevoInteresPendiente,
                            nuevoTotalPendiente,
                            formatoMoneda,
                            formatoFecha
                    );

            copiaCliente.setFixedHeight(
                    altoCopia
            );

            tablaHoja.addCell(
                    copiaCliente
            );

            // =================================================
            // LÍNEA DE CORTE
            // =================================================

            PdfPCell corte =
                    crearLineaCorte();

            corte.setFixedHeight(
                    altoCorte
            );

            tablaHoja.addCell(
                    corte
            );

            // =================================================
            // COPIA KITY
            // EXACTAMENTE EL MISMO CONTENIDO
            // =================================================

            PdfPCell copiaKity =
                    crearCopiaRenovacion(
                            "COPIA KITY",
                            renovacion,
                            prestamo,
                            cliente,
                            usuario,
                            capitalPendiente,
                            interesPagado,
                            nuevoInteresPendiente,
                            nuevoTotalPendiente,
                            formatoMoneda,
                            formatoFecha
                    );

            copiaKity.setFixedHeight(
                    altoCopia
            );

            tablaHoja.addCell(
                    copiaKity
            );

            documento.add(
                    tablaHoja
            );

            documento.close();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Error al generar la constancia de renovación."
            );

            e.printStackTrace();

            if (
                    documento.isOpen()
            ) {

                documento.close();
            }

            return false;
        }
    }

    // =====================================================
    // COPIA DE RENOVACIÓN
    //
    // ESTE MISMO MÉTODO SE USA PARA:
    // - COPIA CLIENTE
    // - COPIA KITY
    //
    // POR LO TANTO AMBAS SON IDÉNTICAS.
    // =====================================================

    private PdfPCell crearCopiaRenovacion(
            String tipoCopia,
            Renovacion renovacion,
            Prestamo prestamo,
            Cliente cliente,
            Usuario usuario,
            double capitalPendiente,
            double interesPagado,
            double nuevoInteresPendiente,
            double nuevoTotalPendiente,
            DecimalFormat formatoMoneda,
            DateTimeFormatter formatoFecha
    ) throws Exception {

        PdfPCell contenedor =
                new PdfPCell();

        contenedor.setBorder(
                Rectangle.NO_BORDER
        );

        contenedor.setPadding(
                4f
        );

        contenedor.setVerticalAlignment(
                Element.ALIGN_TOP
        );

        // =================================================
        // FUENTES
        // =================================================

        Font fuenteCopia =
                new Font(
                        Font.HELVETICA,
                        7,
                        Font.BOLD,
                        COLOR_SECUNDARIO
                );

        Font fuenteTitulo =
                new Font(
                        Font.HELVETICA,
                        10,
                        Font.BOLD,
                        COLOR_PRINCIPAL
                );

        Font fuenteSubtitulo =
                new Font(
                        Font.HELVETICA,
                        8,
                        Font.BOLD,
                        COLOR_PRINCIPAL
                );

        Font fuenteNormal =
                new Font(
                        Font.HELVETICA,
                        7,
                        Font.NORMAL,
                        Color.BLACK
                );

        Font fuenteNegrita =
                new Font(
                        Font.HELVETICA,
                        7,
                        Font.BOLD,
                        Color.BLACK
                );

        Font fuenteNota =
                new Font(
                        Font.HELVETICA,
                        6,
                        Font.ITALIC,
                        COLOR_SECUNDARIO
                );

        // =================================================
        // TIPO DE COPIA
        // =================================================

        Paragraph lblCopia =
                new Paragraph(
                        tipoCopia,
                        fuenteCopia
                );

        lblCopia.setAlignment(
                Element.ALIGN_RIGHT
        );

        lblCopia.setSpacingAfter(
                1f
        );

        contenedor.addElement(
                lblCopia
        );

        // =================================================
        // CABECERA
        // =================================================

        PdfPTable cabecera =
                new PdfPTable(
                        new float[]{
                                0.8f,
                                3.2f
                        }
                );

        cabecera.setWidthPercentage(
                100
        );

        cabecera.setSpacingAfter(
                2f
        );

        // =================================================
        // LOGO
        // =================================================

        PdfPCell celdaLogo =
                new PdfPCell();

        celdaLogo.setBorder(
                Rectangle.NO_BORDER
        );

        celdaLogo.setVerticalAlignment(
                Element.ALIGN_MIDDLE
        );

        celdaLogo.setHorizontalAlignment(
                Element.ALIGN_CENTER
        );

        try {

            URL urlLogo =
                    getClass()
                            .getResource(
                                    "/imagenes/logo.png"
                            );

            if (
                    urlLogo != null
            ) {

                Image logo =
                        Image.getInstance(
                                urlLogo
                        );

                logo.scaleToFit(
                        38f,
                        28f
                );

                logo.setAlignment(
                        Element.ALIGN_CENTER
                );

                celdaLogo.addElement(
                        logo
                );

            } else {

                agregarTextoLogo(
                        celdaLogo,
                        fuenteTitulo
                );
            }

        } catch (Exception e) {

            agregarTextoLogo(
                    celdaLogo,
                    fuenteTitulo
            );
        }

        cabecera.addCell(
                celdaLogo
        );

        // =================================================
        // TÍTULO
        // =================================================

        PdfPCell celdaTitulo =
                new PdfPCell();

        celdaTitulo.setBorder(
                Rectangle.NO_BORDER
        );

        celdaTitulo.setVerticalAlignment(
                Element.ALIGN_MIDDLE
        );

        Paragraph negocio =
                new Paragraph(
                        "CASA DE PRÉSTAMOS KITY",
                        fuenteTitulo
                );

        negocio.setAlignment(
                Element.ALIGN_CENTER
        );

        negocio.setSpacingAfter(
                1f
        );

        celdaTitulo.addElement(
                negocio
        );

        Paragraph constancia =
                new Paragraph(
                        "CONSTANCIA DE RENOVACIÓN",
                        fuenteSubtitulo
                );

        constancia.setAlignment(
                Element.ALIGN_CENTER
        );

        celdaTitulo.addElement(
                constancia
        );

        cabecera.addCell(
                celdaTitulo
        );

        contenedor.addElement(
                cabecera
        );

        // =================================================
        // CÓDIGO Y FECHA
        // =================================================

        PdfPTable tablaCabecera =
                new PdfPTable(
                        2
                );

        tablaCabecera.setWidthPercentage(
                100
        );

        tablaCabecera.setWidths(
                new float[]{
                        1.2f,
                        1f
                }
        );

        tablaCabecera.setSpacingAfter(
                2f
        );

        tablaCabecera.addCell(
                crearCeldaSinBorde(
                        "Renovación: "
                                + renovacion
                                        .getCodigoRenovacion(),
                        fuenteNegrita,
                        Element.ALIGN_LEFT
                )
        );

        tablaCabecera.addCell(
                crearCeldaSinBorde(
                        "Fecha: "
                                + renovacion
                                        .getFechaRenovacion()
                                        .format(
                                                formatoFecha
                                        ),
                        fuenteNormal,
                        Element.ALIGN_RIGHT
                )
        );

        contenedor.addElement(
                tablaCabecera
        );

        // =================================================
        // CLIENTE
        // =================================================

        PdfPTable datos =
                new PdfPTable(
                        1
                );

        datos.setWidthPercentage(
                100
        );

        datos.setSpacingAfter(
                2f
        );

        agregarDatoSimple(
                datos,
                "Cliente: ",
                cliente.obtenerNombreCompleto(),
                fuenteNegrita,
                fuenteNormal
        );

        agregarDatoSimple(
                datos,
                "CI: ",
                cliente.getCi(),
                fuenteNegrita,
                fuenteNormal
        );

        agregarDatoSimple(
                datos,
                "Préstamo: ",
                prestamo.getCodigoPrestamo(),
                fuenteNegrita,
                fuenteNormal
        );

        agregarDatoSimple(
                datos,
                "Renovación N°: ",
                String.valueOf(
                        renovacion
                                .getNumeroRenovacion()
                ),
                fuenteNegrita,
                fuenteNormal
        );

        contenedor.addElement(
                datos
        );

        // =================================================
        // DETALLE
        // =================================================

        PdfPTable detalle =
                new PdfPTable(
                        new float[]{
                                2f,
                                1.2f
                        }
                );

        detalle.setWidthPercentage(
                100
        );

        detalle.setSpacingBefore(
                2f
        );

        detalle.setSpacingAfter(
                2f
        );

        // =================================================
        // ENCABEZADOS
        // =================================================

        PdfPCell encabezadoConcepto =
                new PdfPCell(
                        new Phrase(
                                "CONCEPTO",
                                fuenteSubtitulo
                        )
                );

        encabezadoConcepto.setBackgroundColor(
                COLOR_FONDO_CABECERA
        );

        encabezadoConcepto.setHorizontalAlignment(
                Element.ALIGN_CENTER
        );

        encabezadoConcepto.setPadding(
                3f
        );

        encabezadoConcepto.setBorderColor(
                COLOR_BORDE
        );

        PdfPCell encabezadoValor =
                new PdfPCell(
                        new Phrase(
                                "VALOR",
                                fuenteSubtitulo
                        )
                );

        encabezadoValor.setBackgroundColor(
                COLOR_FONDO_CABECERA
        );

        encabezadoValor.setHorizontalAlignment(
                Element.ALIGN_CENTER
        );

        encabezadoValor.setPadding(
                3f
        );

        encabezadoValor.setBorderColor(
                COLOR_BORDE
        );

        detalle.addCell(
                encabezadoConcepto
        );

        detalle.addCell(
                encabezadoValor
        );

        // =================================================
        // CAPITAL
        // =================================================

        agregarFila(
                detalle,
                "Capital pendiente",
                "Bs. "
                        + formatoMoneda.format(
                                capitalPendiente
                        ),
                fuenteNormal,
                false
        );

        // =================================================
        // TASA
        // =================================================

        agregarFila(
                detalle,
                "Tasa de interés",
                formatoMoneda.format(
                        renovacion
                                .getTasaInteres()
                )
                        + " %",
                fuenteNormal,
                false
        );

        // =================================================
        // INTERÉS PAGADO
        // =================================================

        agregarFila(
                detalle,
                "Interés pagado",
                "Bs. "
                        + formatoMoneda.format(
                                interesPagado
                        ),
                fuenteNegrita,
                true
        );

        // =================================================
        // NUEVO INTERÉS
        // =================================================

        agregarFila(
                detalle,
                "Nuevo interés pendiente",
                "Bs. "
                        + formatoMoneda.format(
                                nuevoInteresPendiente
                        ),
                fuenteNormal,
                false
        );

        // =================================================
        // TOTAL
        // =================================================

        agregarFila(
                detalle,
                "Nuevo total pendiente",
                "Bs. "
                        + formatoMoneda.format(
                                nuevoTotalPendiente
                        ),
                fuenteNegrita,
                true
        );

        // =================================================
        // VENCIMIENTO ANTERIOR
        // =================================================

        agregarFila(
                detalle,
                "Vencimiento anterior",
                renovacion
                        .getFechaVencimientoAnterior()
                        .format(
                                formatoFecha
                        ),
                fuenteNormal,
                false
        );

        // =================================================
        // NUEVO VENCIMIENTO
        // =================================================

        agregarFila(
                detalle,
                "Nuevo vencimiento",
                renovacion
                        .getNuevaFechaVencimiento()
                        .format(
                                formatoFecha
                        ),
                fuenteNegrita,
                true
        );

        contenedor.addElement(
                detalle
        );

        // =================================================
        // EXPLICACIÓN
        // =================================================

        Paragraph explicacion =
                new Paragraph(
                        "El cliente pagó Bs. "
                                + formatoMoneda.format(
                                        interesPagado
                                )
                                + " por concepto de interés. "
                                + "El capital de Bs. "
                                + formatoMoneda.format(
                                        capitalPendiente
                                )
                                + " se mantiene pendiente. "
                                + "Se establece como nuevo vencimiento "
                                + renovacion
                                        .getNuevaFechaVencimiento()
                                        .format(
                                                formatoFecha
                                        )
                                + ".",
                        fuenteNota
                );

        explicacion.setAlignment(
                Element.ALIGN_JUSTIFIED
        );

        explicacion.setLeading(
                7f
        );

        explicacion.setSpacingBefore(
                1f
        );

        contenedor.addElement(
                explicacion
        );

        // =================================================
        // GARANTÍA
        // =================================================

        Paragraph garantia =
                new Paragraph(
                        "La garantía asociada al préstamo "
                                + "permanece en custodia de Casa de "
                                + "Préstamos KITY hasta la cancelación "
                                + "total de la obligación.",
                        fuenteNota
                );

        garantia.setAlignment(
                Element.ALIGN_JUSTIFIED
        );

        garantia.setLeading(
                7f
        );

        garantia.setSpacingBefore(
                2f
        );

        contenedor.addElement(
                garantia
        );

        // =================================================
        // OBSERVACIONES
        // =================================================

        if (
                renovacion.getObservaciones() != null
                        && !renovacion
                                .getObservaciones()
                                .isBlank()
        ) {

            Paragraph observacion =
                    new Paragraph(
                            "Obs.: "
                                    + renovacion
                                            .getObservaciones(),
                            fuenteNota
                    );

            observacion.setSpacingBefore(
                    1f
            );

            contenedor.addElement(
                    observacion
            );
        }

        // =================================================
        // REGISTRADO POR
        // =================================================

        Paragraph registrado =
                new Paragraph(
                        "Registrado por: "
                                + usuario
                                        .obtenerNombreCompleto(),
                        fuenteNota
                );

        registrado.setSpacingBefore(
                1f
        );

        contenedor.addElement(
                registrado
        );

        // =================================================
        // FIRMAS
        // =================================================

        PdfPTable firmas =
                new PdfPTable(
                        2
                );

        firmas.setWidthPercentage(
                100
        );

        firmas.setSpacingBefore(
                8f
        );

        firmas.setWidths(
                new float[]{
                        1f,
                        1f
                }
        );

        firmas.addCell(
                crearCeldaSinBorde(
                        "____________________\n"
                                + "Firma cliente",
                        fuenteNormal,
                        Element.ALIGN_CENTER
                )
        );

        firmas.addCell(
                crearCeldaSinBorde(
                        "____________________\n"
                                + "Firma / Sello KITY",
                        fuenteNormal,
                        Element.ALIGN_CENTER
                )
        );

        contenedor.addElement(
                firmas
        );

        // =================================================
        // NOTA FINAL
        // =================================================

        Paragraph nota =
                new Paragraph(
                        "Esta constancia acredita el pago "
                                + "del interés y la ampliación del plazo. "
                                + "No constituye amortización del capital.",
                        fuenteNota
                );

        nota.setAlignment(
                Element.ALIGN_CENTER
        );

        nota.setSpacingBefore(
                2f
        );

        contenedor.addElement(
                nota
        );

        return contenedor;
    }

    // =====================================================
    // LOGO TEXTO
    // =====================================================

    private void agregarTextoLogo(
            PdfPCell celda,
            Font fuente
    ) {

        Paragraph textoLogo =
                new Paragraph(
                        "KITY",
                        fuente
                );

        textoLogo.setAlignment(
                Element.ALIGN_CENTER
        );

        celda.addElement(
                textoLogo
        );
    }

    // =====================================================
    // CORTE
    // =====================================================

    private PdfPCell crearLineaCorte() {

        Font fuente =
                new Font(
                        Font.HELVETICA,
                        6,
                        Font.BOLD,
                        COLOR_SECUNDARIO
                );

        PdfPCell celda =
                new PdfPCell(
                        new Phrase(
                                "- - - - - - - - - - - - - "
                                        + "CORTAR AQUÍ"
                                        + " - - - - - - - - - - - - -",
                                fuente
                        )
                );

        celda.setBorder(
                Rectangle.NO_BORDER
        );

        celda.setHorizontalAlignment(
                Element.ALIGN_CENTER
        );

        celda.setVerticalAlignment(
                Element.ALIGN_MIDDLE
        );

        celda.setPadding(
                1f
        );

        return celda;
    }

    // =====================================================
    // DATO SIMPLE
    // =====================================================

    private void agregarDatoSimple(
            PdfPTable tabla,
            String titulo,
            String valor,
            Font fuenteTitulo,
            Font fuenteNormal
    ) {

        Paragraph parrafo =
                new Paragraph();

        parrafo.setLeading(
                8f
        );

        parrafo.add(
                new Phrase(
                        titulo,
                        fuenteTitulo
                )
        );

        parrafo.add(
                new Phrase(
                        valor == null
                                ? ""
                                : valor,
                        fuenteNormal
                )
        );

        PdfPCell celda =
                new PdfPCell();

        celda.setBorder(
                Rectangle.NO_BORDER
        );

        celda.setPadding(
                1f
        );

        celda.addElement(
                parrafo
        );

        tabla.addCell(
                celda
        );
    }

    // =====================================================
    // FILA
    // =====================================================

    private void agregarFila(
            PdfPTable tabla,
            String concepto,
            String valor,
            Font fuente,
            boolean destacar
    ) {

        PdfPCell celdaConcepto =
                new PdfPCell(
                        new Phrase(
                                concepto,
                                fuente
                        )
                );

        PdfPCell celdaValor =
                new PdfPCell(
                        new Phrase(
                                valor,
                                fuente
                        )
                );

        celdaConcepto.setPadding(
                2.5f
        );

        celdaValor.setPadding(
                2.5f
        );

        celdaConcepto.setBorderColor(
                COLOR_BORDE
        );

        celdaValor.setBorderColor(
                COLOR_BORDE
        );

        celdaValor.setHorizontalAlignment(
                Element.ALIGN_RIGHT
        );

        if (
                destacar
        ) {

            celdaConcepto.setBackgroundColor(
                    COLOR_FONDO_DESTACADO
            );

            celdaValor.setBackgroundColor(
                    COLOR_FONDO_DESTACADO
            );
        }

        tabla.addCell(
                celdaConcepto
        );

        tabla.addCell(
                celdaValor
        );
    }

    // =====================================================
    // CELDA SIN BORDE
    // =====================================================

    private PdfPCell crearCeldaSinBorde(
            String texto,
            Font fuente,
            int alineacion
    ) {

        PdfPCell celda =
                new PdfPCell(
                        new Paragraph(
                                texto,
                                fuente
                        )
                );

        celda.setBorder(
                Rectangle.NO_BORDER
        );

        celda.setHorizontalAlignment(
                alineacion
        );

        celda.setPadding(
                1.5f
        );

        return celda;
    }

    // =====================================================
    // REDONDEAR
    // =====================================================

    private double redondear(
            double valor
    ) {

        return Math.round(
                valor * 100.0
        ) / 100.0;
    }
}