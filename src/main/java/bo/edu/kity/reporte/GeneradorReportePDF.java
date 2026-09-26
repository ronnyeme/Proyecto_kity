package bo.edu.kity.reporte;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JTable;
import javax.swing.table.TableModel;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfPageEventHelper;
import com.lowagie.text.pdf.PdfWriter;

public class GeneradorReportePDF {

    // =====================================================
    // FORMATOS
    // =====================================================

    private static final DateTimeFormatter FORMATO_ARCHIVO =
            DateTimeFormatter.ofPattern(
                    "yyyyMMdd_HHmmss"
            );

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern(
                    "dd/MM/yyyy HH:mm:ss"
            );

    private static final DecimalFormat FORMATO_DINERO =
            new DecimalFormat(
                    "#,##0.00"
            );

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
                    68,
                    84,
                    110
            );

    private static final Color COLOR_ENCABEZADO_TABLA =
            new Color(
                    52,
                    73,
                    102
            );

    private static final Color COLOR_FILA_ALTERNA =
            new Color(
                    244,
                    247,
                    250
            );

    private static final Color COLOR_BORDE =
            new Color(
                    205,
                    211,
                    220
            );

    private static final Color COLOR_TARJETA =
            new Color(
                    240,
                    244,
                    248
            );

    private static final Color COLOR_TEXTO_SECUNDARIO =
            new Color(
                    90,
                    100,
                    115
            );

    private static final Color COLOR_BLANCO =
            Color.WHITE;

    // =====================================================
    // GENERAR REPORTE
    // =====================================================

    public boolean generar(
            String tituloReporte,
            String descripcion,
            JTable tabla
    ) {

        if (
                tabla == null
                || tabla.getColumnCount() == 0
                || tabla.getRowCount() == 0
        ) {

            return false;
        }

        Document documento = null;

        try {

            // =================================================
            // CARPETA
            // =================================================

            File carpeta =
                    new File(
                            "reportes/reportes_generales"
                    );

            if (!carpeta.exists()) {

                boolean creada =
                        carpeta.mkdirs();

                if (
                        !creada
                        && !carpeta.exists()
                ) {

                    return false;
                }
            }

            // =================================================
            // NOMBRE DEL ARCHIVO
            // =================================================

            String nombreBase =
                    limpiarNombreArchivo(
                            tituloReporte
                    );

            String fechaArchivo =
                    LocalDateTime.now()
                            .format(
                                    FORMATO_ARCHIVO
                            );

            String nombreArchivo =
                    nombreBase
                            + "_"
                            + fechaArchivo
                            + ".pdf";

            File archivo =
                    new File(
                            carpeta,
                            nombreArchivo
                    );

            // =================================================
            // ORIENTACIÓN
            // =================================================

            Rectangle pagina;

            if (
                    tabla.getColumnCount() >= 7
            ) {

                pagina =
                        PageSize.A4.rotate();

            } else {

                pagina =
                        PageSize.A4;
            }

            // =================================================
            // DOCUMENTO
            // =================================================

            documento =
                    new Document(
                            pagina,
                            30,
                            30,
                            40,
                            45
                    );

            PdfWriter writer =
                    PdfWriter.getInstance(
                            documento,
                            new FileOutputStream(
                                    archivo
                            )
                    );

            writer.setPageEvent(
                    new EventoPiePagina()
            );

            documento.open();

            // =================================================
            // ENCABEZADO
            // =================================================

            agregarEncabezado(
                    documento,
                    tituloReporte,
                    descripcion
            );

            // =================================================
            // RESUMEN FINANCIERO
            // =================================================

            if (
                    esResumenFinanciero(
                            tituloReporte
                    )
            ) {

                agregarResumenFinanciero(
                        documento,
                        tabla
                );

            } else {

                // =============================================
                // TABLA NORMAL
                // =============================================

                agregarTablaGeneral(
                        documento,
                        tabla
                );
            }

            // =================================================
            // TOTAL REGISTROS
            // =================================================

            agregarTotalRegistros(
                    documento,
                    tabla.getRowCount()
            );

            // =================================================
            // NOTA
            // =================================================

            agregarNotaFinal(
                    documento
            );

            documento.close();

            System.out.println(
                    "Reporte generado correctamente:"
            );

            System.out.println(
                    archivo.getAbsolutePath()
            );

            return true;

        } catch (
                Exception e
        ) {

            System.out.println(
                    "Error al generar el reporte PDF."
            );

            e.printStackTrace();

            if (
                    documento != null
                    && documento.isOpen()
            ) {

                documento.close();
            }

            return false;
        }
    }

    // =====================================================
    // ENCABEZADO
    // =====================================================

    private void agregarEncabezado(
            Document documento,
            String tituloReporte,
            String descripcion
    ) throws Exception {

        PdfPTable tablaEncabezado =
                new PdfPTable(
                        new float[]{
                                1.2f,
                                4.8f
                        }
                );

        tablaEncabezado.setWidthPercentage(
                100
        );

        tablaEncabezado.setSpacingAfter(
                12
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
                        85,
                        65
                );

                logo.setAlignment(
                        Element.ALIGN_CENTER
                );

                celdaLogo.addElement(
                        logo
                );

            } else {

                agregarTextoLogo(
                        celdaLogo
                );
            }

        } catch (
                Exception e
        ) {

            agregarTextoLogo(
                    celdaLogo
            );
        }

        tablaEncabezado.addCell(
                celdaLogo
        );

        // =================================================
        // INFORMACIÓN
        // =================================================

        PdfPCell celdaInformacion =
                new PdfPCell();

        celdaInformacion.setBorder(
                Rectangle.NO_BORDER
        );

        celdaInformacion.setVerticalAlignment(
                Element.ALIGN_MIDDLE
        );

        Font fuenteSistema =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        17,
                        COLOR_PRINCIPAL
                );

        Paragraph sistema =
                new Paragraph(
                        "SISTEMA DE GESTIÓN DE PRÉSTAMOS KITY",
                        fuenteSistema
                );

        sistema.setSpacingAfter(
                4
        );

        celdaInformacion.addElement(
                sistema
        );

        Font fuenteReporte =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        13,
                        COLOR_SECUNDARIO
                );

        Paragraph reporte =
                new Paragraph(
                        tituloReporte.toUpperCase(),
                        fuenteReporte
                );

        reporte.setSpacingAfter(
                4
        );

        celdaInformacion.addElement(
                reporte
        );

        if (
                descripcion != null
                && !descripcion.isBlank()
        ) {

            Font fuenteDescripcion =
                    FontFactory.getFont(
                            FontFactory.HELVETICA,
                            9,
                            COLOR_TEXTO_SECUNDARIO
                    );

            Paragraph parrafoDescripcion =
                    new Paragraph(
                            descripcion,
                            fuenteDescripcion
                    );

            parrafoDescripcion.setSpacingAfter(
                    4
            );

            celdaInformacion.addElement(
                    parrafoDescripcion
            );
        }

        Font fuenteFecha =
                FontFactory.getFont(
                        FontFactory.HELVETICA,
                        8,
                        COLOR_TEXTO_SECUNDARIO
                );

        Paragraph fecha =
                new Paragraph(
                        "Generado: "
                                + LocalDateTime.now()
                                        .format(
                                                FORMATO_FECHA
                                        ),
                        fuenteFecha
                );

        celdaInformacion.addElement(
                fecha
        );

        tablaEncabezado.addCell(
                celdaInformacion
        );

        documento.add(
                tablaEncabezado
        );

        // =================================================
        // LÍNEA
        // =================================================

        PdfPTable linea =
                new PdfPTable(
                        1
                );

        linea.setWidthPercentage(
                100
        );

        linea.setSpacingAfter(
                15
        );

        PdfPCell celdaLinea =
                new PdfPCell(
                        new Phrase(
                                ""
                        )
                );

        celdaLinea.setFixedHeight(
                3
        );

        celdaLinea.setBackgroundColor(
                COLOR_PRINCIPAL
        );

        celdaLinea.setBorder(
                Rectangle.NO_BORDER
        );

        linea.addCell(
                celdaLinea
        );

        documento.add(
                linea
        );
    }

    // =====================================================
    // LOGO TEXTO
    // =====================================================

    private void agregarTextoLogo(
            PdfPCell celda
    ) {

        Font fuente =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        25,
                        COLOR_PRINCIPAL
                );

        Paragraph texto =
                new Paragraph(
                        "KITY",
                        fuente
                );

        texto.setAlignment(
                Element.ALIGN_CENTER
        );

        celda.addElement(
                texto
        );
    }

    // =====================================================
    // TABLA GENERAL
    // =====================================================

    private void agregarTablaGeneral(
            Document documento,
            JTable tabla
    ) throws Exception {

        TableModel modelo =
                tabla.getModel();

        int columnas =
                modelo.getColumnCount();

        PdfPTable tablaPdf =
                new PdfPTable(
                        columnas
                );

        tablaPdf.setWidthPercentage(
                100
        );

        tablaPdf.setHeaderRows(
                1
        );

        tablaPdf.setSpacingBefore(
                5
        );

        // =================================================
        // ENCABEZADOS
        // =================================================

        Font fuenteEncabezado =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        columnas >= 9 ? 7 : 8,
                        COLOR_BLANCO
                );

        for (
                int columna = 0;
                columna < columnas;
                columna++
        ) {

            PdfPCell celda =
                    new PdfPCell(
                            new Phrase(
                                    modelo.getColumnName(
                                            columna
                                    ),
                                    fuenteEncabezado
                            )
                    );

            celda.setBackgroundColor(
                    COLOR_ENCABEZADO_TABLA
            );

            celda.setHorizontalAlignment(
                    Element.ALIGN_CENTER
            );

            celda.setVerticalAlignment(
                    Element.ALIGN_MIDDLE
            );

            celda.setPadding(
                    6
            );

            celda.setBorderColor(
                    COLOR_BORDE
            );

            tablaPdf.addCell(
                    celda
            );
        }

        // =================================================
        // DATOS
        // =================================================

        Font fuenteDatos =
                FontFactory.getFont(
                        FontFactory.HELVETICA,
                        columnas >= 9 ? 7 : 8,
                        Color.BLACK
                );

        for (
                int fila = 0;
                fila < modelo.getRowCount();
                fila++
        ) {

            for (
                    int columna = 0;
                    columna < columnas;
                    columna++
            ) {

                Object valor =
                        modelo.getValueAt(
                                fila,
                                columna
                        );

                String nombreColumna =
                        modelo.getColumnName(
                                columna
                        );

                String texto =
                        formatearValor(
                                nombreColumna,
                                valor
                        );

                PdfPCell celda =
                        new PdfPCell(
                                new Phrase(
                                        texto,
                                        fuenteDatos
                                )
                        );

                if (
                        fila % 2 != 0
                ) {

                    celda.setBackgroundColor(
                            COLOR_FILA_ALTERNA
                    );
                }

                celda.setVerticalAlignment(
                        Element.ALIGN_MIDDLE
                );

                celda.setPadding(
                        5
                );

                celda.setBorderColor(
                        COLOR_BORDE
                );

                if (
                        esColumnaMonetaria(
                                nombreColumna
                        )
                ) {

                    celda.setHorizontalAlignment(
                            Element.ALIGN_RIGHT
                    );

                } else if (
                        esColumnaCentrada(
                                nombreColumna
                        )
                ) {

                    celda.setHorizontalAlignment(
                            Element.ALIGN_CENTER
                    );

                } else {

                    celda.setHorizontalAlignment(
                            Element.ALIGN_LEFT
                    );
                }

                tablaPdf.addCell(
                        celda
                );
            }
        }

        documento.add(
                tablaPdf
        );
    }

    // =====================================================
    // RESUMEN FINANCIERO
    // =====================================================

    private void agregarResumenFinanciero(
            Document documento,
            JTable tabla
    ) throws Exception {

        if (
                tabla.getRowCount() == 0
        ) {

            return;
        }

        TableModel modelo =
                tabla.getModel();

        // =================================================
        // PRIMER BLOQUE: CANTIDADES
        // =================================================

        PdfPTable tarjetasCantidad =
                new PdfPTable(
                        4
                );

        tarjetasCantidad.setWidthPercentage(
                100
        );

        tarjetasCantidad.setSpacingAfter(
                12
        );

        agregarTarjeta(
                tarjetasCantidad,
                "TOTAL PRÉSTAMOS",
                obtenerValor(
                        modelo,
                        0,
                        "Préstamos"
                ),
                false
        );

        agregarTarjeta(
                tarjetasCantidad,
                "ACTIVOS",
                obtenerValor(
                        modelo,
                        0,
                        "Activos"
                ),
                false
        );

        agregarTarjeta(
                tarjetasCantidad,
                "VENCIDOS",
                obtenerValor(
                        modelo,
                        0,
                        "Vencidos"
                ),
                false
        );

        agregarTarjeta(
                tarjetasCantidad,
                "CANCELADOS",
                obtenerValor(
                        modelo,
                        0,
                        "Cancelados"
                ),
                false
        );

        documento.add(
                tarjetasCantidad
        );

        // =================================================
        // SEGUNDO BLOQUE
        // =================================================

        PdfPTable tarjetasFinancieras1 =
                new PdfPTable(
                        3
                );

        tarjetasFinancieras1.setWidthPercentage(
                100
        );

        tarjetasFinancieras1.setSpacingAfter(
                10
        );

        agregarTarjeta(
                tarjetasFinancieras1,
                "CAPITAL PRESTADO",
                obtenerValor(
                        modelo,
                        0,
                        "Capital prestado"
                ),
                true
        );

        agregarTarjeta(
                tarjetasFinancieras1,
                "CAPITAL PENDIENTE",
                obtenerValor(
                        modelo,
                        0,
                        "Capital pendiente"
                ),
                true
        );

        agregarTarjeta(
                tarjetasFinancieras1,
                "INTERÉS PENDIENTE",
                obtenerValor(
                        modelo,
                        0,
                        "Interés pendiente"
                ),
                true
        );

        documento.add(
                tarjetasFinancieras1
        );

        // =================================================
        // TERCER BLOQUE
        // =================================================

        PdfPTable tarjetasFinancieras2 =
                new PdfPTable(
                        3
                );

        tarjetasFinancieras2.setWidthPercentage(
                100
        );

        agregarTarjeta(
                tarjetasFinancieras2,
                "TOTAL COBRADO",
                obtenerValor(
                        modelo,
                        0,
                        "Total cobrado"
                ),
                true
        );

        agregarTarjeta(
                tarjetasFinancieras2,
                "INTERESES COBRADOS",
                obtenerValor(
                        modelo,
                        0,
                        "Intereses cobrados"
                ),
                true
        );

        agregarTarjeta(
                tarjetasFinancieras2,
                "CAPITAL RECUPERADO",
                obtenerValor(
                        modelo,
                        0,
                        "Capital recuperado"
                ),
                true
        );

        documento.add(
                tarjetasFinancieras2
        );
    }

    // =====================================================
    // TARJETA
    // =====================================================

    private void agregarTarjeta(
            PdfPTable tabla,
            String titulo,
            Object valor,
            boolean dinero
    ) {

        PdfPCell celda =
                new PdfPCell();

        celda.setBackgroundColor(
                COLOR_TARJETA
        );

        celda.setBorderColor(
                COLOR_BORDE
        );

        celda.setPadding(
                12
        );

        Font fuenteTitulo =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        8,
                        COLOR_TEXTO_SECUNDARIO
                );

        Paragraph lblTitulo =
                new Paragraph(
                        titulo,
                        fuenteTitulo
                );

        lblTitulo.setAlignment(
                Element.ALIGN_CENTER
        );

        lblTitulo.setSpacingAfter(
                7
        );

        celda.addElement(
                lblTitulo
        );

        Font fuenteValor =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        14,
                        COLOR_PRINCIPAL
                );

        String textoValor;

        if (
                dinero
        ) {

            textoValor =
                    "Bs. "
                            + formatearNumero(
                                    valor
                            );

        } else {

            textoValor =
                    valor == null
                            ? "0"
                            : valor.toString();
        }

        Paragraph lblValor =
                new Paragraph(
                        textoValor,
                        fuenteValor
                );

        lblValor.setAlignment(
                Element.ALIGN_CENTER
        );

        celda.addElement(
                lblValor
        );

        tabla.addCell(
                celda
        );
    }

    // =====================================================
    // OBTENER VALOR POR COLUMNA
    // =====================================================

    private Object obtenerValor(
            TableModel modelo,
            int fila,
            String nombreColumna
    ) {

        for (
                int i = 0;
                i < modelo.getColumnCount();
                i++
        ) {

            if (
                    modelo.getColumnName(i)
                            .equalsIgnoreCase(
                                    nombreColumna
                            )
            ) {

                return modelo.getValueAt(
                        fila,
                        i
                );
            }
        }

        return 0;
    }

    // =====================================================
    // TOTAL DE REGISTROS
    // =====================================================

    private void agregarTotalRegistros(
            Document documento,
            int total
    ) throws Exception {

        Font fuente =
                FontFactory.getFont(
                        FontFactory.HELVETICA_BOLD,
                        9,
                        COLOR_PRINCIPAL
                );

        Paragraph parrafo =
                new Paragraph(
                        "Total de registros: "
                                + total,
                        fuente
                );

        parrafo.setAlignment(
                Element.ALIGN_RIGHT
        );

        parrafo.setSpacingBefore(
                10
        );

        documento.add(
                parrafo
        );
    }

    // =====================================================
    // NOTA FINAL
    // =====================================================

    private void agregarNotaFinal(
            Document documento
    ) throws Exception {

        Font fuente =
                FontFactory.getFont(
                        FontFactory.HELVETICA_OBLIQUE,
                        8,
                        COLOR_TEXTO_SECUNDARIO
                );

        Paragraph nota =
                new Paragraph(
                        "Documento generado automáticamente "
                                + "a partir de la información "
                                + "registrada en el Sistema KITY.",
                        fuente
                );

        nota.setAlignment(
                Element.ALIGN_CENTER
        );

        nota.setSpacingBefore(
                18
        );

        documento.add(
                nota
        );
    }

    // =====================================================
    // FORMATEAR VALORES
    // =====================================================

    private String formatearValor(
            String columna,
            Object valor
    ) {

        if (
                valor == null
        ) {

            return "";
        }

        if (
                esColumnaMonetaria(
                        columna
                )
                && valor instanceof Number
        ) {

            return "Bs. "
                    + FORMATO_DINERO.format(
                            ((Number) valor)
                                    .doubleValue()
                    );
        }

        if (
                columna.toLowerCase()
                        .contains(
                                "tasa"
                        )
                && valor instanceof Number
        ) {

            return FORMATO_DINERO.format(
                    ((Number) valor)
                            .doubleValue()
            )
                    + " %";
        }

        return valor.toString();
    }

    // =====================================================
    // FORMATEAR NÚMERO
    // =====================================================

    private String formatearNumero(
            Object valor
    ) {

        if (
                valor instanceof Number
        ) {

            return FORMATO_DINERO.format(
                    ((Number) valor)
                            .doubleValue()
            );
        }

        if (
                valor == null
        ) {

            return "0.00";
        }

        try {

            return FORMATO_DINERO.format(
                    Double.parseDouble(
                            valor.toString()
                    )
            );

        } catch (
                NumberFormatException e
        ) {

            return valor.toString();
        }
    }

    // =====================================================
    // COLUMNA MONETARIA
    // =====================================================

    private boolean esColumnaMonetaria(
            String columna
    ) {

        String texto =
                columna.toLowerCase();

        return texto.equals("monto")
                || texto.equals("pago")
                || texto.equals("interés")
                || texto.equals("capital")
                || texto.equals("valor")
                || texto.contains(
                        "capital pendiente"
                )
                || texto.contains(
                        "interés pendiente"
                )
                || texto.contains(
                        "saldo"
                )
                || texto.contains(
                        "capital prestado"
                )
                || texto.contains(
                        "total cobrado"
                )
                || texto.contains(
                        "intereses cobrados"
                )
                || texto.contains(
                        "capital recuperado"
                );
    }

    // =====================================================
    // COLUMNA CENTRADA
    // =====================================================

    private boolean esColumnaCentrada(
            String columna
    ) {

        String texto =
                columna.toLowerCase();

        return texto.contains(
                "código"
        )
                || texto.contains(
                        "recibo"
                )
                || texto.contains(
                        "fecha"
                )
                || texto.contains(
                        "vencimiento"
                )
                || texto.contains(
                        "estado"
                )
                || texto.contains(
                        "tipo"
                )
                || texto.contains(
                        "ci"
                )
                || texto.contains(
                        "plazo"
                )
                || texto.contains(
                        "tasa"
                )
                || texto.contains(
                        "garantía"
                )
                || texto.contains(
                        "préstamo"
                );
    }

    // =====================================================
    // RESUMEN FINANCIERO
    // =====================================================

    private boolean esResumenFinanciero(
            String titulo
    ) {

        if (
                titulo == null
        ) {

            return false;
        }

        return titulo
                .toLowerCase()
                .contains(
                        "resumen financiero"
                );
    }

    // =====================================================
    // LIMPIAR NOMBRE
    // =====================================================

    private String limpiarNombreArchivo(
            String texto
    ) {

        if (
                texto == null
                || texto.isBlank()
        ) {

            return "REPORTE";
        }

        return texto
                .toUpperCase()
                .replace(
                        "Á",
                        "A"
                )
                .replace(
                        "É",
                        "E"
                )
                .replace(
                        "Í",
                        "I"
                )
                .replace(
                        "Ó",
                        "O"
                )
                .replace(
                        "Ú",
                        "U"
                )
                .replace(
                        "Ñ",
                        "N"
                )
                .replaceAll(
                        "[^A-Z0-9]+",
                        "_"
                )
                .replaceAll(
                        "^_+|_+$",
                        ""
                );
    }

    // =====================================================
    // PIE DE PÁGINA
    // =====================================================

    private static class EventoPiePagina
            extends PdfPageEventHelper {

        @Override
        public void onEndPage(
                PdfWriter writer,
                Document document
        ) {

            try {

                Font fuente =
                        FontFactory.getFont(
                                FontFactory.HELVETICA,
                                8,
                                COLOR_TEXTO_SECUNDARIO
                        );

                PdfPTable pie =
                        new PdfPTable(
                                2
                        );

                pie.setTotalWidth(
                        document.getPageSize()
                                .getWidth()
                                - document.leftMargin()
                                - document.rightMargin()
                );

                PdfPCell izquierda =
                        new PdfPCell(
                                new Phrase(
                                        "Sistema KITY - Reporte generado automáticamente",
                                        fuente
                                )
                        );

                izquierda.setBorder(
                        Rectangle.TOP
                );

                izquierda.setBorderColor(
                        COLOR_BORDE
                );

                izquierda.setPaddingTop(
                        5
                );

                PdfPCell derecha =
                        new PdfPCell(
                                new Phrase(
                                        "Página "
                                                + writer.getPageNumber(),
                                        fuente
                                )
                        );

                derecha.setHorizontalAlignment(
                        Element.ALIGN_RIGHT
                );

                derecha.setBorder(
                        Rectangle.TOP
                );

                derecha.setBorderColor(
                        COLOR_BORDE
                );

                derecha.setPaddingTop(
                        5
                );

                pie.addCell(
                        izquierda
                );

                pie.addCell(
                        derecha
                );

                pie.writeSelectedRows(
                        0,
                        -1,
                        document.leftMargin(),
                        document.bottomMargin(),
                        writer.getDirectContent()
                );

            } catch (
                    Exception e
            ) {

                e.printStackTrace();
            }
        }
    }
}