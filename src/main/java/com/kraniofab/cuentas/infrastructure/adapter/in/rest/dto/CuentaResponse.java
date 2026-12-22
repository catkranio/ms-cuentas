package com.kraniofab.cuentas.infrastructure.adapter.in.rest.dto;

import com.kraniofab.cuentas.domain.model.Cuenta;
import java.math.BigDecimal;
import java.time.LocalDate;

public record CuentaResponse(
        String numero,
        String titular,
        String tipo,
        BigDecimal saldo,
        String moneda,
        String estado,
        LocalDate fechaApertura) {

    public static CuentaResponse desde(Cuenta c) {
        return new CuentaResponse(c.numero(), c.titular(), c.tipo().name(),
                c.saldo(), c.moneda(), c.estado().name(), c.fechaApertura());
    }
}
