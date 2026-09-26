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
import bo.edu.kity.modelo.Pago;
import bo.edu.kity.modelo.Prestamo;
import bo.edu.kity.modelo.Usuario;

public class GeneradorReciboPago {

    // =====================================================
    // MEDIDAS
    // =====================================================

    /*
     * 1 cm = 72 / 2.54 puntos PDF
     */
    private static final float PUNTOS_POR_CM =
            72f / 2.54f;

    /*
     * Hoja solicitada:
     *
     * 10 cm de ancho
     * 27 cm de alto
     */
    private static final float ANCHO_HOJA =
            10f * PUNTOS_POR_CM;

    private static final float ALTO_HOJA =
            27f * PUNTOS_POR_CM;

    private static final Rectangle TAMANO_HOJA =
            new Rectangle(
                    ANCHO_HOJA,
                    ALTO_HOJA
            );

    // =====================================================
    // MÁRGENES
    // =====================================================

    /*
     * Aproximadamente 3 mm.
     */
    private static final float MARGEN =
            8.5f;

    // =====================================================
    // COLORES
    // =====================================================

    private static final Color COLOR_PRINCIPAL =
            new Color(
                    35,
                    45,
                    65
            );

    private static final Color COLOR_SECUNDARIO =
            new Color(
                    85,
                    95,
                    110
            );

    private static final Color COLOR_FONDO_CABECERA =
            new Color(
                    238,
                    242,
                    247
            );

    private static final Color COLOR_FONDO_TOTAL =
            new Color(
                    230,
                    238,
                    247
            );

    private static final Color COLOR_BORDE =
            new Color(
                    190,
                    198,
                    210
            );

    // =====================================================
    // GENERAR
    // =====================================================

    public boolean generar(
            Pago pago,
            Prestamo prestamo,
            Cliente cliente,
            Usuario usuario,
            double saldoAnterior,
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

            // =================================================
            // FORMATOS
            // =================================================

            DecimalFormat formatoMoneda =
                    new DecimalFormat(
                            "#,##0.00"
                    );

            DateTimeFormatter formatoFecha =
                    DateTimeFormatter.ofPattern(
                            "dd/MM/yyyy"
                    );

            // =================================================
            // CONTENEDOR DE TODA LA HOJA
            // =================================================

            PdfPTable tablaHoja =
                    new PdfPTable(
                            1
                    );

            tablaHoja.setWidthPercentage(
                    100
            );

            /*
             * Alto útil disponible dentro
             * de los márgenes.
             */
            float altoUtil =
                    ALTO_HOJA
                            - documento.topMargin()
                            - documento.bottomMargin();

            /*
             * Reservamos espacio para
             * la línea de corte.
             */
            float altoCorte =
                    15f;

            float altoCopia =
                    (altoUtil - altoCorte)
                            / 2f;

            // =================================================
            // COPIA CLIENTE
            // =================================================

            PdfPCell copiaCliente =
                    crearCopiaRecibo(
                            "COPIA CLIENTE",
                            pago,
                            prestamo,
                            cliente,
                            usuario,
                            saldoAnterior,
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
            // LÍNEA PARA CORTAR
            // =================================================

            PdfPCell lineaCorte =
                    crearLineaCorte();

            lineaCorte.setFixedHeight(
                    altoCorte
            );

            tablaHoja.addCell(
                    lineaCorte
            );

            // =================================================
            // COPIA KITY
            // =================================================

            PdfPCell copiaKity =
                    crearCopiaRecibo(
                            "COPIA KITY",
                            pago,
                            prestamo,
                            cliente,
                            usuario,
                            saldoAnterior,
                            formatoMoneda,
                            formatoFecha
                    );

            copiaKity.setFixedHeight(
                    altoCopia
            );

            tablaHoja.addCell(
                    copiaKity
            );

            // =================================================
            // AGREGAR A DOCUMENTO
            // =================================================

            documento.add(
                    tablaHoja
            );

            documento.close();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Error al generar el recibo PDF."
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
    // CREAR UNA COPIA DEL RECIBO
    // =====================================================

    private PdfPCell crearCopiaRecibo(
            String tipoCopia,
            Pago pago,
            Prestamo prestamo,
            Cliente cliente,
            Usuario usuario,
            double saldoAnterior,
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
        // CABECERA LOGO + NOMBRE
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

                Paragraph textoLogo =
                        new Paragraph(
                                "KITY",
                                fuenteTitulo
                        );

                textoLogo.setAlignment(
                        Element.ALIGN_CENTER
                );

                celdaLogo.addElement(
                        textoLogo
                );
            }

        } catch (Exception e) {

            Paragraph textoLogo =
                    new Paragraph(
                            "KITY",
                            fuenteTitulo
                    );

            textoLogo.setAlignment(
                    Element.ALIGN_CENTER
            );

            celdaLogo.addElement(
                    textoLogo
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

        Paragraph recibo =
                new Paragraph(
                        "RECIBO DE PAGO",
                        fuenteSubtitulo
                );

        recibo.setAlignment(
                Element.ALIGN_CENTER
        );

        celdaTitulo.addElement(
                recibo
        );

        cabecera.addCell(
                celdaTitulo
        );

        contenedor.addElement(
                cabecera
        );

        // =================================================
        // NÚMERO Y FECHA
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
                        "Recibo: "
                                + pago.getNumeroRecibo(),
                        fuenteNegrita,
                        Element.ALIGN_LEFT
                )
        );

        tablaCabecera.addCell(
                crearCeldaSinBorde(
                        "Fecha: "
                                + pago
                                .getFechaPago()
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
        // CLIENTE Y PRÉSTAMO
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

        PdfPCell encabezadoMonto =
                new PdfPCell(
                        new Phrase(
                                "MONTO",
                                fuenteSubtitulo
                        )
                );

        encabezadoMonto.setBackgroundColor(
                COLOR_FONDO_CABECERA
        );

        encabezadoMonto.setHorizontalAlignment(
                Element.ALIGN_CENTER
        );

        encabezadoMonto.setPadding(
                3f
        );

        encabezadoMonto.setBorderColor(
                COLOR_BORDE
        );

        detalle.addCell(
                encabezadoConcepto
        );

        detalle.addCell(
                encabezadoMonto
        );

        // =================================================
        // FILAS
        // =================================================

        agregarFilaMonto(
                detalle,
                "Monto del préstamo",
                "Bs. "
                        + formatoMoneda.format(
                        prestamo.getMontoPrestamo()
                ),
                fuenteNormal,
                false
        );

        agregarFilaMonto(
                detalle,
                "Saldo anterior",
                "Bs. "
                        + formatoMoneda.format(
                        saldoAnterior
                ),
                fuenteNormal,
                false
        );

        agregarFilaMonto(
                detalle,
                "Monto pagado",
                "Bs. "
                        + formatoMoneda.format(
                        pago.getMontoPago()
                ),
                fuenteNegrita,
                true
        );

        agregarFilaMonto(
                detalle,
                "Aplicado a interés",
                "Bs. "
                        + formatoMoneda.format(
                        pago.getMontoInteres()
                ),
                fuenteNormal,
                false
        );

        agregarFilaMonto(
                detalle,
                "Aplicado a capital",
                "Bs. "
                        + formatoMoneda.format(
                        pago.getMontoCapital()
                ),
                fuenteNormal,
                false
        );

        agregarFilaMonto(
                detalle,
                "Saldo restante",
                "Bs. "
                        + formatoMoneda.format(
                        pago.getSaldoRestante()
                ),
                fuenteNegrita,
                true
        );

        contenedor.addElement(
                detalle
        );

        // =================================================
        // TIPO DE PAGO
        // =================================================

        Paragraph tipoPago =
                new Paragraph(
                        "Tipo de pago: "
                                + pago.getTipoPago(),
                        fuenteNegrita
                );

        tipoPago.setAlignment(
                Element.ALIGN_CENTER
        );

        tipoPago.setSpacingBefore(
                1f
        );

        tipoPago.setSpacingAfter(
                1f
        );

        contenedor.addElement(
                tipoPago
        );

        // =================================================
        // OBSERVACIÓN
        // =================================================

        if (
                pago.getObservaciones() != null
                        && !pago
                        .getObservaciones()
                        .isBlank()
        ) {

            Paragraph observaciones =
                    new Paragraph(
                            "Obs.: "
                                    + pago.getObservaciones(),
                            fuenteNota
                    );

            observaciones.setSpacingBefore(
                    1f
            );

            observaciones.setSpacingAfter(
                    1f
            );

            contenedor.addElement(
                    observaciones
            );
        }

        // =================================================
        // REGISTRADO POR
        // =================================================

        Paragraph registradoPor =
                new Paragraph(
                        "Registrado por: "
                                + usuario
                                .obtenerNombreCompleto(),
                        fuenteNota
                );

        registradoPor.setSpacingBefore(
                1f
        );

        contenedor.addElement(
                registradoPor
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
                9f
        );

        firmas.setWidths(
                new float[]{
                        1f,
                        1f
                }
        );

        PdfPCell firmaCliente =
                crearCeldaSinBorde(
                        "____________________\n"
                                + "Firma cliente",
                        fuenteNormal,
                        Element.ALIGN_CENTER
                );

        PdfPCell firmaKity =
                crearCeldaSinBorde(
                        "____________________\n"
                                + "Firma / Sello KITY",
                        fuenteNormal,
                        Element.ALIGN_CENTER
                );

        firmas.addCell(
                firmaCliente
        );

        firmas.addCell(
                firmaKity
        );

        contenedor.addElement(
                firmas
        );

        // =================================================
        // NOTA
        // =================================================

        Paragraph nota =
                new Paragraph(
                        "Este documento acredita únicamente "
                                + "el pago detallado en el presente recibo.",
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
    // LÍNEA DE CORTE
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
    // FILA DE MONTO
    // =====================================================

    private void agregarFilaMonto(
            PdfPTable tabla,
            String concepto,
            String monto,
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

        PdfPCell celdaMonto =
                new PdfPCell(
                        new Phrase(
                                monto,
                                fuente
                        )
                );

        celdaConcepto.setPadding(
                2.5f
        );

        celdaMonto.setPadding(
                2.5f
        );

        celdaConcepto.setBorderColor(
                COLOR_BORDE
        );

        celdaMonto.setBorderColor(
                COLOR_BORDE
        );

        celdaMonto.setHorizontalAlignment(
                Element.ALIGN_RIGHT
        );

        if (destacar) {

            celdaConcepto.setBackgroundColor(
                    COLOR_FONDO_TOTAL
            );

            celdaMonto.setBackgroundColor(
                    COLOR_FONDO_TOTAL
            );
        }

        tabla.addCell(
                celdaConcepto
        );

        tabla.addCell(
                celdaMonto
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
}