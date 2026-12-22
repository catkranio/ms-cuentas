package com.kraniofab.cuentas.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Entidad de dominio: cuenta bancaria. No depende de ningún framework.
 */
public record Cuenta(
        String numero,
        String titular,
        TipoCuenta tipo,
        BigDecimal saldo,
        String moneda,
        EstadoCuenta estado,
        LocalDate fechaApertura) {

    public Cuenta {
        Objects.requireNonNull(numero, "El número de cuenta es obligatorio");
        Objects.requireNonNull(titular, "El titular es obligatorio");
        Objects.requireNonNull(tipo, "El tipo de cuenta es obligatorio");
        Objects.requireNonNull(saldo, "El saldo es obligatorio");
        Objects.requireNonNull(moneda, "La moneda es obligatoria");
        Objects.requireNonNull(estado, "El estado es obligatorio");
        Objects.requireNonNull(fechaApertura, "La fecha de apertura es obligatoria");
    }

    public boolean estaActiva() {
        return estado == EstadoCuenta.ACTIVA;
    }
}
