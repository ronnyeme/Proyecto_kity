package bo.edu.kity.reporte;

import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import bo.edu.kity.modelo.Cliente;
import bo.edu.kity.modelo.Garantia;
import bo.edu.kity.modelo.Prestamo;
import bo.edu.kity.modelo.Usuario;

public class GeneradorContrato {

    public boolean generar(
            Prestamo prestamo,
            Cliente cliente,
            Garantia garantia,
            Usuario usuario,
            String rutaArchivo
    ) {

        /*
         * Tamaño carta.
         * Márgenes compactos para mantener
         * el contrato en una sola hoja.
         */
        Document documento =
                new Document(
                        PageSize.LETTER,
                        55,
                        55,
                        40,
                        35
                );

        try {

            PdfWriter.getInstance(
                    documento,
                    new FileOutputStream(
                            rutaArchivo
                    )
            );

            documento.open();

            // ========================================
            // FUENTES
            // ========================================

            Font fuenteTitulo =
                    new Font(
                            Font.HELVETICA,
                            14,
                            Font.BOLD
                                    | Font.UNDERLINE
                    );

            Font fuenteClausula =
                    new Font(
                            Font.HELVETICA,
                            10,
                            Font.BOLD
                                    | Font.UNDERLINE
                    );

            Font fuenteNormal =
                    new Font(
                            Font.HELVETICA,
                            9.5f,
                            Font.NORMAL
                    );

            Font fuenteNegrita =
                    new Font(
                            Font.HELVETICA,
                            9.5f,
                            Font.BOLD
                    );

            Font fuenteTabla =
                    new Font(
                            Font.HELVETICA,
                            8.5f,
                            Font.NORMAL
                    );

            Font fuenteTablaTitulo =
                    new Font(
                            Font.HELVETICA,
                            8.5f,
                            Font.BOLD
                    );

            Font fuenteRegistro =
                    new Font(
                            Font.HELVETICA,
                            7,
                            Font.ITALIC
                    );
// ========================================
// FORMATOS Y CÁLCULOS
// ========================================

DecimalFormat formatoMoneda =
        new DecimalFormat(
                "#,##0.00"
        );

DecimalFormat formatoPorcentaje =
        new DecimalFormat(
                "#,##0.00"
        );

// Capital realmente prestado
double montoCapital =
        prestamo.getMontoPrestamo();

// Interés del préstamo
double montoInteres =
        montoCapital
                * prestamo.getTasaInteres()
                / 100.0;

montoInteres =
        Math.round(
                montoInteres * 100.0
        ) / 100.0;

// Total que deberá cancelar el cliente
double montoTotal =
        montoCapital
                + montoInteres;

montoTotal =
        Math.round(
                montoTotal * 100.0
        ) / 100.0;

// Formato de fechas
DateTimeFormatter formatoFecha =
        DateTimeFormatter.ofPattern(
                "dd/MM/yyyy"
        );

DateTimeFormatter formatoMes =
        DateTimeFormatter.ofPattern(
                "MMMM",
                new Locale(
                        "es",
                        "BO"
                )
        );
            // ========================================
            // TÍTULO
            // ========================================

            Paragraph titulo =
                    new Paragraph(
                            "CONTRATO PRIVADO DE PRÉSTAMO DE DINERO",
                            fuenteTitulo
                    );

            titulo.setAlignment(
                    Element.ALIGN_CENTER
            );

            titulo.setSpacingAfter(
                    18f
            );

            documento.add(
                    titulo
            );

            // ========================================
            // COMPARECIENTES
            // ========================================

            Paragraph comparecientes =
                    new Paragraph(
                            "",
                            fuenteNormal
                    );

            comparecientes.add(
                    "Comparecen a la celebración "
                            + "del presente contrato, "
                            + "por una parte "
            );

            comparecientes.add(
                    new Phrase(
                            cliente
                                    .obtenerNombreCompleto()
                                    .toUpperCase(),
                            fuenteNegrita
                    )
            );

            comparecientes.add(
                    ", con número de carnet "
                            + cliente.getCi()
                            + ", en calidad de "
            );

            comparecientes.add(
                    new Phrase(
                            "DEUDOR",
                            fuenteNegrita
                    )
            );

            comparecientes.add(
                    ", y por otra parte, "
            );

            comparecientes.add(
        new Phrase(
                usuario
                        .obtenerNombreCompleto()
                        .toUpperCase(),
                fuenteNegrita
        )
);

comparecientes.add(
        ", con número de carnet "
                + usuario.getCi()
                + ", en calidad de "
);

comparecientes.add(
        new Phrase(
                "PARTE ACREEDORA",
                fuenteNegrita
        )
);

            comparecientes.add(
                    ", quienes acuerdan libremente "
                            + "lo siguiente:"
            );

            configurarParrafo(
                    comparecientes
            );

            documento.add(
                    comparecientes
            );

            // ========================================
            // PRIMERA
            // ========================================

            agregarClausula(
                    documento,
                    "PRIMERA. - MONTO Y PLAZO",
                    fuenteClausula
            );

           Paragraph primera =
        new Paragraph(
                "",
                fuenteNormal
        );

primera.add(
        "El DEUDOR declara haber recibido "
                + "de la PARTE ACREEDORA, "
                + "a su entera satisfacción, "
                + "la suma de "
);

primera.add(
        new Phrase(
                "Bs. "
                        + formatoMoneda.format(
                                montoCapital
                        ),
                fuenteNegrita
        )
);

primera.add(
        " en calidad de capital. Aplicando "
                + "la tasa de interés pactada del "
);

primera.add(
        new Phrase(
                formatoPorcentaje.format(
                        prestamo.getTasaInteres()
                ) + "%",
                fuenteNegrita
        )
);

primera.add(
        ", equivalente a "
);

primera.add(
        new Phrase(
                "Bs. "
                        + formatoMoneda.format(
                                montoInteres
                        ),
                fuenteNegrita
        )
);

primera.add(
        ", el monto total a cancelar "
                + "al vencimiento será de "
);

primera.add(
        new Phrase(
                "Bs. "
                        + formatoMoneda.format(
                                montoTotal
                        ),
                fuenteNegrita
        )
);

primera.add(
        ". Dicha obligación se establece "
                + "por el plazo de "
);

primera.add(
        new Phrase(
                prestamo.getPlazo() == 1
                        ? "1 mes"
                        : prestamo.getPlazo()
                                + " meses",
                fuenteNegrita
        )
);

primera.add(
        ", contado a partir de la firma "
                + "del presente documento, "
                + "con vencimiento en fecha "
                + prestamo
                        .getFechaVencimiento()
                        .format(
                                formatoFecha
                        )
                + ". En caso de no poder cancelar "
                + "el capital al vencimiento, "
                + "el préstamo podrá renovarse "
                + "mediante el pago del interés "
                + "correspondiente, sin reducir "
                + "el capital pendiente."
);

configurarParrafo(
        primera
);

documento.add(
        primera
);

            // ========================================
            // SEGUNDA
            // ========================================

            agregarClausula(
                    documento,
                    "SEGUNDA. - INTERESES POR MORA",
                    fuenteClausula
            );

            Paragraph segunda =
                    new Paragraph(
                            "En caso de retraso en el pago, "
                                    + "se aplicará un interés "
                                    + "moratorio del 3% por día "
                                    + "sobre el saldo adeudado. "
                                    + "Dicho interés será calculado "
                                    + "desde el día siguiente al "
                                    + "vencimiento del plazo pactado "
                                    + "hasta la fecha de pago total.",
                            fuenteNormal
                    );

            configurarParrafo(
                    segunda
            );

            documento.add(
                    segunda
            );

            // ========================================
            // TERCERA
            // ========================================

            agregarClausula(
                    documento,
                    "TERCERA. - GARANTÍA",
                    fuenteClausula
            );

            Paragraph tercera =
                    new Paragraph(
                            "",
                            fuenteNormal
                    );

            tercera.add(
                    "El DEUDOR garantiza el cumplimiento "
                            + "de esta obligación con todos "
                            + "sus bienes presentes y futuros, "
                            + "muebles e inmuebles. "
                            + "Adicionalmente, entrega en "
                            + "garantía prendaria el siguiente bien: "
            );

            tercera.add(
                    new Phrase(
                            garantia.getDescripcion(),
                            fuenteNegrita
                    )
            );

            tercera.add(
                    ", identificado con código "
            );

            tercera.add(
                    new Phrase(
                            garantia.getCodigoGarantia(),
                            fuenteNegrita
                    )
            );

            tercera.add(
                    ". La garantía permanecerá en custodia "
                            + "de la PARTE ACREEDORA mientras "
                            + "exista saldo pendiente y será "
                            + "liberada una vez cancelada "
                            + "totalmente la deuda."
            );

            configurarParrafo(
                    tercera
            );

            documento.add(
                    tercera
            );

           // ========================================
// TABLA RESUMEN
// ========================================

PdfPTable tabla =
        new PdfPTable(4);

tabla.setWidthPercentage(
        100
);

tabla.setSpacingBefore(
        6f
);

tabla.setSpacingAfter(
        6f
);

tabla.setWidths(
        new float[]{
                1.25f,
                1f,
                1.25f,
                1f
        }
);

// ----------------------------------------
// FILA 1
// Código préstamo | Capital
// ----------------------------------------

agregarDato(
        tabla,
        "Préstamo",
        prestamo.getCodigoPrestamo(),
        fuenteTablaTitulo,
        fuenteTabla
);

agregarDato(
        tabla,
        "Capital",
        "Bs. "
                + formatoMoneda.format(
                        montoCapital
                ),
        fuenteTablaTitulo,
        fuenteTabla
);

// ----------------------------------------
// FILA 2
// Interés (%) | Interés en Bs.
// ----------------------------------------

agregarDato(
        tabla,
        "Interés",
        formatoPorcentaje.format(
                prestamo.getTasaInteres()
        ) + "%",
        fuenteTablaTitulo,
        fuenteTabla
);

agregarDato(
        tabla,
        "Interés Bs.",
        "Bs. "
                + formatoMoneda.format(
                        montoInteres
                ),
        fuenteTablaTitulo,
        fuenteTabla
);

// ----------------------------------------
// FILA 3
// Total a pagar | Plazo
// ----------------------------------------

agregarDato(
        tabla,
        "Total a pagar",
        "Bs. "
                + formatoMoneda.format(
                        montoTotal
                ),
        fuenteTablaTitulo,
        fuenteTabla
);

agregarDato(
        tabla,
        "Plazo",
        prestamo.getPlazo() == 1
                ? "1 mes"
                : prestamo.getPlazo()
                        + " meses",
        fuenteTablaTitulo,
        fuenteTabla
);

// ----------------------------------------
// FILA 4
// Fecha préstamo | Vencimiento
// ----------------------------------------

agregarDato(
        tabla,
        "Fecha préstamo",
        prestamo
                .getFechaPrestamo()
                .format(
                        formatoFecha
                ),
        fuenteTablaTitulo,
        fuenteTabla
);

agregarDato(
        tabla,
        "Vencimiento",
        prestamo
                .getFechaVencimiento()
                .format(
                        formatoFecha
                ),
        fuenteTablaTitulo,
        fuenteTabla
);

// ----------------------------------------
// FILA 5
// Garantía | Saldo capital
// ----------------------------------------

agregarDato(
        tabla,
        "Garantía",
        garantia.getCodigoGarantia(),
        fuenteTablaTitulo,
        fuenteTabla
);

agregarDato(
        tabla,
        "Saldo capital",
        "Bs. "
                + formatoMoneda.format(
                        prestamo.getSaldoPendiente()
                ),
        fuenteTablaTitulo,
        fuenteTabla
);

documento.add(
        tabla
);

            // ========================================
            // CUARTA
            // ========================================

            agregarClausula(
                    documento,
                    "CUARTA. - ACEPTACIÓN Y FIRMAS",
                    fuenteClausula
            );

            String mes =
                    prestamo
                            .getFechaPrestamo()
                            .format(
                                    formatoMes
                            );

            Paragraph cuarta =
                    new Paragraph(
                            "Las partes declaran su conformidad "
                                    + "con todas las cláusulas del "
                                    + "presente contrato, firmando "
                                    + "por duplicado (un original y "
                                    + "una copia) en la ciudad de "
                                    + "Potosí, a los "
                                    + prestamo
                                            .getFechaPrestamo()
                                            .getDayOfMonth()
                                    + " días del mes de "
                                    + mes
                                    + " del año "
                                    + prestamo
                                            .getFechaPrestamo()
                                            .getYear()
                                    + ".",
                            fuenteNormal
                    );

            configurarParrafo(
                    cuarta
            );

            documento.add(
                    cuarta
            );

            // ========================================
            // FIRMAS
            // ========================================

            PdfPTable tablaFirmas =
                    new PdfPTable(2);

            tablaFirmas.setWidthPercentage(
                    100
            );

            tablaFirmas.setSpacingBefore(
                    30f
            );

            tablaFirmas.setWidths(
                    new float[]{
                            1f,
                            1f
                    }
            );

            PdfPCell firmaAcreedora =
        crearCeldaSinBorde(
                "____________________________\n"
                        + usuario
                                .obtenerNombreCompleto()
                                .toUpperCase()
                        + "\nC.I. "
                        + usuario.getCi()
                        + "\nCASA DE PRÉSTAMOS KITY\n"
                        + "PARTE ACREEDORA",
                fuenteNormal,
                Element.ALIGN_CENTER
        );
            PdfPCell firmaDeudor =
                    crearCeldaSinBorde(
                            "____________________________\n"
                                    + cliente
                                            .obtenerNombreCompleto()
                                            .toUpperCase()
                                    + "\nC.I. "
                                    + cliente.getCi()
                                    + "\nDEUDOR",
                            fuenteNormal,
                            Element.ALIGN_CENTER
                    );

            tablaFirmas.addCell(
                    firmaAcreedora
            );

            tablaFirmas.addCell(
                    firmaDeudor
            );

            documento.add(
                    tablaFirmas
            );

            // ========================================
            // REGISTRO DEL SISTEMA
            // ========================================

            

       

            documento.close();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Error al generar el contrato PDF."
            );

            e.printStackTrace();

            if (documento.isOpen()) {

                documento.close();
            }

            return false;
        }
    }

    // ========================================
    // FORMATO DE PÁRRAFOS
    // ========================================

    private void configurarParrafo(
            Paragraph parrafo
    ) {

        parrafo.setAlignment(
                Element.ALIGN_JUSTIFIED
        );

        parrafo.setLeading(
                16f
        );

        parrafo.setSpacingAfter(
                7f
        );
    }

    // ========================================
    // TÍTULOS DE CLÁUSULAS
    // ========================================

    private void agregarClausula(
            Document documento,
            String texto,
            Font fuente
    ) throws Exception {

        Paragraph titulo =
                new Paragraph(
                        texto,
                        fuente
                );

        titulo.setSpacingBefore(
                5f
        );

        titulo.setSpacingAfter(
                2f
        );

        documento.add(
                titulo
        );
    }

    // ========================================
    // DATOS DE LA TABLA
    // ========================================

    private void agregarDato(
            PdfPTable tabla,
            String titulo,
            String valor,
            Font fuenteTitulo,
            Font fuenteValor
    ) {

        PdfPCell celdaTitulo =
                new PdfPCell(
                        new Paragraph(
                                titulo,
                                fuenteTitulo
                        )
                );

        PdfPCell celdaValor =
                new PdfPCell(
                        new Paragraph(
                                valor,
                                fuenteValor
                        )
                );

        celdaTitulo.setPadding(
                3f
        );

        celdaValor.setPadding(
                3f
        );

        tabla.addCell(
                celdaTitulo
        );

        tabla.addCell(
                celdaValor
        );
    }

    // ========================================
    // CELDAS SIN BORDE
    // ========================================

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
                PdfPCell.NO_BORDER
        );

        celda.setHorizontalAlignment(
                alineacion
        );

        celda.setPadding(
                2f
        );

        return celda;
    }
}