package bo.edu.kity.servicio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import bo.edu.kity.conexion.Conexion;
import bo.edu.kity.modelo.Pago;
import bo.edu.kity.modelo.Prestamo;

public class PrestamoServicio {

    // ========================================
    // REGISTRAR PRÉSTAMO
    // ========================================

    public boolean registrarPrestamo(
            Prestamo prestamo,
            int idUsuarioAuditoria
    ) {
        ultimoError = null;
        Connection conexion =
                Conexion.getConexion();

        if (conexion == null) {

            return false;
        }

        String sqlPrestamo = """
                INSERT INTO prestamo (
                    id_cliente,
                    id_usuario,
                    id_garantia,
                    codigo_prestamo,
                    monto_prestamo,
                    tasa_interes,
                    plazo,
                    fecha_prestamo,
                    fecha_vencimiento,
                    saldo_pendiente,
                    interes_pendiente,
                    observaciones,
                    estado,
                    fecha_registro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        String sqlGarantia = """
                UPDATE garantia
                SET estado = 'EMPEÑADA'
                WHERE id_garantia = ?
                  AND estado = 'DISPONIBLE'
                """;

        String sqlAuditoria = """
                INSERT INTO auditoria (
                    id_usuario,
                    accion,
                    descripcion,
                    fecha,
                    hora
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        try {

            conexion.setAutoCommit(
                    false
            );

            try (
                    PreparedStatement sentenciaPrestamo =
                            conexion.prepareStatement(
                                    sqlPrestamo
                            );

                    PreparedStatement sentenciaGarantia =
                            conexion.prepareStatement(
                                    sqlGarantia
                            );

                    PreparedStatement sentenciaAuditoria =
                            conexion.prepareStatement(
                                    sqlAuditoria
                            )
            ) {

                // ========================================
                // PRÉSTAMO
                // ========================================

                sentenciaPrestamo.setInt(
                        1,
                        prestamo.getIdCliente()
                );

                sentenciaPrestamo.setInt(
                        2,
                        prestamo.getIdUsuario()
                );

                sentenciaPrestamo.setInt(
                        3,
                        prestamo.getIdGarantia()
                );

                sentenciaPrestamo.setString(
                        4,
                        prestamo.getCodigoPrestamo()
                );

                sentenciaPrestamo.setDouble(
                        5,
                        prestamo.getMontoPrestamo()
                );

                sentenciaPrestamo.setDouble(
                        6,
                        prestamo.getTasaInteres()
                );

                sentenciaPrestamo.setInt(
                        7,
                        prestamo.getPlazo()
                );

                sentenciaPrestamo.setDate(
                        8,
                        java.sql.Date.valueOf(
                                prestamo.getFechaPrestamo()
                        )
                );

                sentenciaPrestamo.setDate(
                        9,
                        java.sql.Date.valueOf(
                                prestamo.getFechaVencimiento()
                        )
                );

                sentenciaPrestamo.setDouble(
                        10,
                        prestamo.getSaldoPendiente()
                );

                // ========================================
                // CALCULAR INTERÉS INICIAL
                // ========================================



                double interesInicial = calcularInteres(
                        prestamo.getSaldoPendiente(),
                        prestamo.getTasaInteres()
                );

                prestamo.setInteresPendiente(interesInicial);



                sentenciaPrestamo.setDouble(
                        11,
                        interesInicial
                );

                sentenciaPrestamo.setString(
                        12,
                        prestamo.getObservaciones()
                );

                sentenciaPrestamo.setString(
                        13,
                        prestamo.getEstado()
                );

                sentenciaPrestamo.setDate(
                        14,
                        java.sql.Date.valueOf(
                                prestamo.getFechaRegistro()
                        )
                );

                int filasPrestamo =
                        sentenciaPrestamo
                                .executeUpdate();

                if (filasPrestamo != 1) {

                    conexion.rollback();

                    return false;
                }

                // ========================================
                // GARANTÍA
                // ========================================

                sentenciaGarantia.setInt(
                        1,
                        prestamo.getIdGarantia()
                );

                int filasGarantia =
                        sentenciaGarantia
                                .executeUpdate();

                if (filasGarantia != 1) {

                    conexion.rollback();

                    return false;
                }

                // ========================================
                // AUDITORÍA
                // ========================================

                sentenciaAuditoria.setInt(
                        1,
                        idUsuarioAuditoria
                );

                sentenciaAuditoria.setString(
                        2,
                        "REGISTRAR_PRESTAMO"
                );

                sentenciaAuditoria.setString(
                        3,
                        "Registró el préstamo "
                                + prestamo.getCodigoPrestamo()
                                + " por Bs. "
                                + prestamo.getMontoPrestamo()
                                + ". Interés inicial: Bs. "
                                + interesInicial
                                + ". Garantía ID "
                                + prestamo.getIdGarantia()
                                + " pasó a EMPEÑADA."
                );

                sentenciaAuditoria.setDate(
                        4,
                        java.sql.Date.valueOf(
                                java.time.LocalDate.now()
                        )
                );

                sentenciaAuditoria.setTime(
                        5,
                        java.sql.Time.valueOf(
                                java.time.LocalTime.now()
                                        .withNano(0)
                        )
                );

                int filasAuditoria =
                        sentenciaAuditoria
                                .executeUpdate();

                if (filasAuditoria != 1) {

                    conexion.rollback();

                    return false;
                }

                conexion.commit();

                return true;
            }

        } catch (SQLException e) {

            try {
                conexion.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            if ("45000".equals(e.getSQLState())) {
                ultimoError = e.getMessage();
            } else {
                ultimoError = null;
            }

            System.out.println(
                    "Error al registrar el préstamo."
            );

            e.printStackTrace();

            return false;
        } finally {

            try {

                conexion.setAutoCommit(
                        true
                );

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // ========================================
    // REGISTRAR PAGO
    // (SOPORTA CANCELACIÓN TOTAL DE VENCIDOS SIN RENOVACIÓN)
    // ========================================

    public boolean registrarPago(
            Pago pago,
            int idUsuarioAuditoria
    ) {

        Connection conexion =
                Conexion.getConexion();

        if (conexion == null) {

            return false;
        }

        // ========================================
        // SQL
        // ========================================

        String sqlBuscarPrestamo = """
                SELECT codigo_prestamo,
                       saldo_pendiente,
                       interes_pendiente,
                       id_garantia,
                       estado,
                       fecha_vencimiento
                FROM prestamo
                WHERE id_prestamo = ?
                FOR UPDATE
                """;

        String sqlPago = """
                INSERT INTO pago (
                    id_prestamo,
                    numero_recibo,
                    fecha_pago,
                    monto_pago,
                    monto_interes,
                    monto_capital,
                    saldo_restante,
                    tipo_pago,
                    observaciones,
                    fecha_registro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        String sqlActualizarPrestamo = """
                UPDATE prestamo
                SET saldo_pendiente = ?,
                    interes_pendiente = ?,
                    estado = ?
                WHERE id_prestamo = ?
                """;

        String sqlLiberarGarantia = """
                UPDATE garantia
                SET estado = 'LIBERADA'
                WHERE id_garantia = ?
                """;

        String sqlAuditoria = """
                INSERT INTO auditoria (
                    id_usuario,
                    accion,
                    descripcion,
                    fecha,
                    hora
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        try {

            conexion.setAutoCommit(
                    false
            );

            // ========================================
            // VARIABLES
            // ========================================

            String codigoPrestamo;

            double capitalPendiente;

            double interesPendiente;

            int idGarantia;

            String estadoActual;

            LocalDate fechaVencimiento;

            // ========================================
            // 1. BUSCAR Y BLOQUEAR PRÉSTAMO
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlBuscarPrestamo
                            )
            ) {

                sentencia.setInt(
                        1,
                        pago.getIdPrestamo()
                );

                try (
                        var resultado =
                                sentencia.executeQuery()
                ) {

                    if (!resultado.next()) {

                        conexion.rollback();

                        return false;
                    }

                    codigoPrestamo =
                            resultado.getString(
                                    "codigo_prestamo"
                            );

                    capitalPendiente =
                            resultado.getDouble(
                                    "saldo_pendiente"
                            );

                    interesPendiente =
                            resultado.getDouble(
                                    "interes_pendiente"
                            );

                    idGarantia =
                            resultado.getInt(
                                    "id_garantia"
                            );

                    estadoActual =
                            resultado.getString(
                                    "estado"
                            );

                    java.sql.Date sqlFechaVenc =
                            resultado.getDate(
                                    "fecha_vencimiento"
                            );

                    fechaVencimiento =
                            sqlFechaVenc != null
                                    ? sqlFechaVenc.toLocalDate()
                                    : null;
                }
            }

            // ========================================
            // 2. VALIDAR ESTADO
            // ========================================

            boolean esVencido =
                    "VENCIDO".equalsIgnoreCase(
                            estadoActual
                    );

            boolean esActivo =
                    "ACTIVO".equalsIgnoreCase(
                            estadoActual
                    );

            if (!esActivo && !esVencido) {

                conexion.rollback();

                return false;
            }

            // ========================================
            // 3. TOTAL PENDIENTE
            // ========================================

            double totalPendiente =
                    capitalPendiente
                            + interesPendiente;

            totalPendiente =
                    redondear(
                            totalPendiente
                    );

            // ========================================
            // 4. VALIDAR MONTO
            // ========================================

            if (pago.getMontoPago() <= 0
                    || pago.getMontoPago()
                    > totalPendiente) {

                conexion.rollback();

                return false;
            }

            double montoPago =
                    redondear(
                            pago.getMontoPago()
                    );

            // Si el contrato está VENCIDO, solo se permite cancelación TOTAL directa (sin renovación)
            if (esVencido && Math.abs(montoPago - totalPendiente) >= 0.01) {

                conexion.rollback();

                return false;
            }

            // ========================================
            // 5. CONTROL:
            // PAGO EXACTO DEL INTERÉS
            // DEBE SER RENOVACIÓN
            // ========================================

            if (interesPendiente > 0
                    && Math.abs(
                    montoPago
                            - interesPendiente
            ) < 0.01) {

                conexion.rollback();

                return false;
            }

            // ========================================
            // 6. APLICAR PRIMERO AL INTERÉS
            // ========================================

            double montoInteresAplicado =
                    Math.min(
                            montoPago,
                            interesPendiente
                    );

            montoInteresAplicado =
                    redondear(
                            montoInteresAplicado
                    );

            double restantePago =
                    montoPago
                            - montoInteresAplicado;

            restantePago =
                    redondear(
                            restantePago
                    );

            // ========================================
            // 7. APLICAR RESTO AL CAPITAL
            // ========================================

            double montoCapitalAplicado =
                    Math.min(
                            restantePago,
                            capitalPendiente
                    );

            montoCapitalAplicado =
                    redondear(
                            montoCapitalAplicado
                    );

            // ========================================
            // 8. NUEVOS SALDOS
            // ========================================

            double nuevoInteresPendiente =
                    interesPendiente
                            - montoInteresAplicado;

            nuevoInteresPendiente =
                    redondear(
                            nuevoInteresPendiente
                    );

            double nuevoCapitalPendiente =
                    capitalPendiente
                            - montoCapitalAplicado;

            nuevoCapitalPendiente =
                    redondear(
                            nuevoCapitalPendiente
                    );

            if (Math.abs(
                    nuevoInteresPendiente
            ) < 0.000001) {

                nuevoInteresPendiente =
                        0.0;
            }

            if (Math.abs(
                    nuevoCapitalPendiente
            ) < 0.000001) {

                nuevoCapitalPendiente =
                        0.0;
            }

            // ========================================
            // 9. TOTAL RESTANTE
            // ========================================

            double totalRestante =
                    nuevoCapitalPendiente
                            + nuevoInteresPendiente;

            totalRestante =
                    redondear(
                            totalRestante
                    );

            if (Math.abs(
                    totalRestante
            ) < 0.000001) {

                totalRestante =
                        0.0;
            }

            // ========================================
            // 10. ESTADO Y TIPO DE PAGO
            // ========================================

            boolean cancelado =
                    nuevoCapitalPendiente == 0.0
                            && nuevoInteresPendiente
                            == 0.0;

            String nuevoEstado =
                    cancelado
                            ? "CANCELADO"
                            : "ACTIVO";

            String tipoPago =
                    cancelado
                            ? "PAGO TOTAL"
                            : "PAGO PARCIAL";

            // ========================================
            // 11. ACTUALIZAR OBJETO PAGO
            // ========================================

            pago.setMontoInteres(
                    montoInteresAplicado
            );

            pago.setMontoCapital(
                    montoCapitalAplicado
            );

            pago.setSaldoRestante(
                    totalRestante
            );

            pago.setTipoPago(
                    tipoPago
            );

            // ========================================
            // 12. INSERTAR PAGO
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlPago
                            )
            ) {

                sentencia.setInt(
                        1,
                        pago.getIdPrestamo()
                );

                sentencia.setString(
                        2,
                        pago.getNumeroRecibo()
                );

                sentencia.setDate(
                        3,
                        java.sql.Date.valueOf(
                                pago.getFechaPago()
                        )
                );

                sentencia.setDouble(
                        4,
                        pago.getMontoPago()
                );

                sentencia.setDouble(
                        5,
                        montoInteresAplicado
                );

                sentencia.setDouble(
                        6,
                        montoCapitalAplicado
                );

                sentencia.setDouble(
                        7,
                        totalRestante
                );

                sentencia.setString(
                        8,
                        tipoPago
                );

                sentencia.setString(
                        9,
                        pago.getObservaciones()
                );

                sentencia.setDate(
                        10,
                        java.sql.Date.valueOf(
                                pago.getFechaRegistro()
                        )
                );

                int filasPago =
                        sentencia.executeUpdate();

                if (filasPago != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // ========================================
            // 13. ACTUALIZAR PRÉSTAMO
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlActualizarPrestamo
                            )
            ) {

                sentencia.setDouble(
                        1,
                        nuevoCapitalPendiente
                );

                sentencia.setDouble(
                        2,
                        nuevoInteresPendiente
                );

                sentencia.setString(
                        3,
                        nuevoEstado
                );

                sentencia.setInt(
                        4,
                        pago.getIdPrestamo()
                );

                int filasPrestamo =
                        sentencia.executeUpdate();

                if (filasPrestamo != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // ========================================
            // 14. LIBERAR GARANTÍA SI TERMINÓ
            // ========================================

            if (cancelado) {

                try (
                        PreparedStatement sentencia =
                                conexion.prepareStatement(
                                        sqlLiberarGarantia
                                )
                ) {

                    sentencia.setInt(
                            1,
                            idGarantia
                    );

                    int filasGarantia =
                            sentencia.executeUpdate();

                    if (filasGarantia != 1) {

                        conexion.rollback();

                        return false;
                    }
                }
            }

            // ========================================
            // 15. AUDITORÍA
            // ========================================

            String accionAuditoria =
                    cancelado
                            ? (esVencido ? "PAGO_TOTAL_VENCIDO" : "PAGO_TOTAL")
                            : "REGISTRAR_PAGO";

            String descripcionAuditoria;

            if (cancelado) {

                String detalleVencido = "";

                if (esVencido && fechaVencimiento != null) {

                    long diasAtraso = Math.max(
                            0,
                            ChronoUnit.DAYS.between(
                                    fechaVencimiento,
                                    pago.getFechaPago()
                            )
                    );

                    String obs = pago.getObservaciones() != null
                            ? pago.getObservaciones()
                            : "Sin motivo especificado";

                    detalleVencido =
                            " (Cancelación directa de contrato VENCIDO sin renovación, "
                                    + diasAtraso
                                    + " día(s) después del vencimiento. Motivo: "
                                    + obs
                                    + ")";
                }

                descripcionAuditoria =
                        "Registró el pago total "
                                + "del préstamo "
                                + codigoPrestamo
                                + " (ID "
                                + pago.getIdPrestamo()
                                + ") por Bs. "
                                + pago.getMontoPago()
                                + ". Interés pagado: Bs. "
                                + montoInteresAplicado
                                + ". Capital pagado: Bs. "
                                + montoCapitalAplicado
                                + ". El préstamo quedó CANCELADO "
                                + "y la garantía ID "
                                + idGarantia
                                + " fue LIBERADA."
                                + detalleVencido;

            } else {

                descripcionAuditoria =
                        "Registró un pago parcial "
                                + "del préstamo ID "
                                + pago.getIdPrestamo()
                                + " por Bs. "
                                + pago.getMontoPago()
                                + ". Aplicado a interés: Bs. "
                                + montoInteresAplicado
                                + ". Aplicado a capital: Bs. "
                                + montoCapitalAplicado
                                + ". Capital pendiente: Bs. "
                                + nuevoCapitalPendiente
                                + ". Interés pendiente: Bs. "
                                + nuevoInteresPendiente
                                + ". Total pendiente: Bs. "
                                + totalRestante;
            }

            try (
                    PreparedStatement sentenciaAuditoria =
                            conexion.prepareStatement(
                                    sqlAuditoria
                            )
            ) {

                sentenciaAuditoria.setInt(
                        1,
                        idUsuarioAuditoria
                );

                sentenciaAuditoria.setString(
                        2,
                        accionAuditoria
                );

                sentenciaAuditoria.setString(
                        3,
                        descripcionAuditoria
                );

                sentenciaAuditoria.setDate(
                        4,
                        java.sql.Date.valueOf(
                                java.time.LocalDate.now()
                        )
                );

                sentenciaAuditoria.setTime(
                        5,
                        java.sql.Time.valueOf(
                                java.time.LocalTime.now()
                                        .withNano(0)
                        )
                );

                int filasAuditoria =
                        sentenciaAuditoria
                                .executeUpdate();

                if (filasAuditoria != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // ========================================
            // 16. CONFIRMAR
            // ========================================

            conexion.commit();

            return true;

        } catch (SQLException e) {

            try {

                conexion.rollback();

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            System.out.println(
                    "Error al registrar el pago."
            );

            e.printStackTrace();

            return false;

        } finally {

            try {

                conexion.setAutoCommit(
                        true
                );

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // ========================================
    // ANULAR PRÉSTAMO
    // ========================================

    public boolean anularPrestamo(
            int idPrestamo,
            String motivo,
            int idUsuarioAuditoria
    ) {

        // ========================================
        // VALIDACIONES INICIALES
        // ========================================

        if (idPrestamo <= 0) {
            return false;
        }

        if (idUsuarioAuditoria <= 0) {
            return false;
        }

        if (motivo == null
                || motivo.trim().isEmpty()) {

            return false;
        }

        motivo = motivo.trim();

        if (motivo.length() > 255) {
            return false;
        }

        Connection conexion =
                Conexion.getConexion();

        if (conexion == null) {
            return false;
        }

        // ========================================
        // SQL
        // ========================================

        String sqlBuscarPrestamo = """
                SELECT
                    codigo_prestamo,
                    id_garantia,
                    estado
                FROM prestamo
                WHERE id_prestamo = ?
                FOR UPDATE
                """;

        String sqlVerificarPagos = """
                SELECT COUNT(*) AS total
                FROM pago
                WHERE id_prestamo = ?
                """;

        String sqlVerificarRenovaciones = """
                SELECT COUNT(*) AS total
                FROM renovacion
                WHERE id_prestamo = ?
                """;

        String sqlAnularPrestamo = """
                UPDATE prestamo
                SET estado = 'ANULADO',
                    motivo_anulacion = ?,
                    fecha_anulacion = NOW(),
                    id_usuario_anulacion = ?
                WHERE id_prestamo = ?
                  AND estado IN ('ACTIVO', 'VENCIDO')
                """;

        String sqlLiberarGarantia = """
                UPDATE garantia
                SET estado = 'DISPONIBLE'
                WHERE id_garantia = ?
                  AND estado = 'EMPEÑADA'
                """;

        String sqlAuditoria = """
                INSERT INTO auditoria (
                    id_usuario,
                    accion,
                    descripcion,
                    fecha,
                    hora
                )
                VALUES (?, ?, ?, ?, ?)
                """;

        try {

            // ========================================
            // INICIAR TRANSACCIÓN
            // ========================================

            conexion.setAutoCommit(false);

            int idGarantia;
            String codigoPrestamo;
            String estadoActual;

            // ========================================
            // 1. BUSCAR Y BLOQUEAR PRÉSTAMO
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlBuscarPrestamo
                            )
            ) {

                sentencia.setInt(
                        1,
                        idPrestamo
                );

                try (
                        var resultado =
                                sentencia.executeQuery()
                ) {

                    if (!resultado.next()) {

                        conexion.rollback();

                        return false;
                    }

                    codigoPrestamo =
                            resultado.getString(
                                    "codigo_prestamo"
                            );

                    idGarantia =
                            resultado.getInt(
                                    "id_garantia"
                            );

                    estadoActual =
                            resultado.getString(
                                    "estado"
                            );
                }
            }

            // ========================================
            // 2. VALIDAR ESTADO
            // ========================================

            if (!"ACTIVO".equalsIgnoreCase(
                    estadoActual
            )
                    && !"VENCIDO".equalsIgnoreCase(
                    estadoActual
            )) {

                conexion.rollback();

                return false;
            }

            // ========================================
            // 3. VERIFICAR PAGOS
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlVerificarPagos
                            )
            ) {

                sentencia.setInt(
                        1,
                        idPrestamo
                );

                try (
                        var resultado =
                                sentencia.executeQuery()
                ) {

                    if (!resultado.next()) {

                        conexion.rollback();

                        return false;
                    }

                    if (resultado.getInt(
                            "total"
                    ) > 0) {

                        conexion.rollback();

                        return false;
                    }
                }
            }

            // ========================================
            // 4. VERIFICAR RENOVACIONES
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlVerificarRenovaciones
                            )
            ) {

                sentencia.setInt(
                        1,
                        idPrestamo
                );

                try (
                        var resultado =
                                sentencia.executeQuery()
                ) {

                    if (!resultado.next()) {

                        conexion.rollback();

                        return false;
                    }

                    if (resultado.getInt(
                            "total"
                    ) > 0) {

                        conexion.rollback();

                        return false;
                    }
                }
            }

            // ========================================
            // 5. ANULAR PRÉSTAMO
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlAnularPrestamo
                            )
            ) {

                sentencia.setString(
                        1,
                        motivo
                );

                sentencia.setInt(
                        2,
                        idUsuarioAuditoria
                );

                sentencia.setInt(
                        3,
                        idPrestamo
                );

                int filasPrestamo =
                        sentencia.executeUpdate();

                if (filasPrestamo != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // ========================================
            // 6. DEVOLVER GARANTÍA A DISPONIBLE
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlLiberarGarantia
                            )
            ) {

                sentencia.setInt(
                        1,
                        idGarantia
                );

                int filasGarantia =
                        sentencia.executeUpdate();

                if (filasGarantia != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // ========================================
            // 7. REGISTRAR AUDITORÍA
            // ========================================

            try (
                    PreparedStatement sentencia =
                            conexion.prepareStatement(
                                    sqlAuditoria
                            )
            ) {

                sentencia.setInt(
                        1,
                        idUsuarioAuditoria
                );

                sentencia.setString(
                        2,
                        "ANULAR_PRESTAMO"
                );

                sentencia.setString(
                        3,
                        "Anuló el préstamo "
                                + codigoPrestamo
                                + ". Motivo: "
                                + motivo
                                + ". La garantía ID "
                                + idGarantia
                                + " volvió a DISPONIBLE."
                );

                sentencia.setDate(
                        4,
                        java.sql.Date.valueOf(
                                java.time.LocalDate.now()
                        )
                );

                sentencia.setTime(
                        5,
                        java.sql.Time.valueOf(
                                java.time.LocalTime.now()
                                        .withNano(0)
                        )
                );

                int filasAuditoria =
                        sentencia.executeUpdate();

                if (filasAuditoria != 1) {

                    conexion.rollback();

                    return false;
                }
            }

            // ========================================
            // 8. CONFIRMAR TRANSACCIÓN
            // ========================================

            conexion.commit();

            return true;

        } catch (SQLException e) {

            try {

                conexion.rollback();

            } catch (SQLException ex) {

                ex.printStackTrace();
            }

            System.out.println(
                    "Error al anular el préstamo."
            );

            e.printStackTrace();

            return false;

        } finally {

            try {

                conexion.setAutoCommit(true);

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }

    // ========================================
    // REDONDEAR DINERO
    // ========================================

    // ========================================
// CÁLCULOS FINANCIEROS CENTRALIZADOS
// ========================================

    public static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    public static double calcularInteres(double capital, double tasaPorcentaje) {
        return redondear(capital * (tasaPorcentaje / 100.0));
    }

    public static double calcularTotalPagar(double capital, double tasaPorcentaje) {
        double interes = calcularInteres(capital, tasaPorcentaje);
        return redondear(capital + interes);
    }
    private String ultimoError;

    public String getUltimoError() {
        return ultimoError;
    }

}
