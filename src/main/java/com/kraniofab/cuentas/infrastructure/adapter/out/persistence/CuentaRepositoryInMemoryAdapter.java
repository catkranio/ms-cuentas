package com.kraniofab.cuentas.infrastructure.adapter.out.persistence;

import com.kraniofab.cuentas.application.port.out.CuentaRepositoryPort;
import com.kraniofab.cuentas.domain.model.Cuenta;
import com.kraniofab.cuentas.domain.model.EstadoCuenta;
import com.kraniofab.cuentas.domain.model.TipoCuenta;
import jakarta.enterprise.context.ApplicationScoped;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/**
 * Adaptador de salida en memoria con datos de ejemplo.
 * Para usar una base de datos real, basta con crear otro adaptador que
 * implemente {@link CuentaRepositoryPort} (p. ej. con Hibernate Panache).
 */
@ApplicationScoped
public class CuentaRepositoryInMemoryAdapter implements CuentaRepositoryPort {

    private final List<Cuenta> cuentas = List.of(
            new Cuenta("0001-0001-01", "Ana García", TipoCuenta.AHORROS,
                    new BigDecimal("2500.75"), "EUR", EstadoCuenta.ACTIVA, LocalDate.of(2019, 3, 15)),
            new Cuenta("0001-0002-02", "Ana García", TipoCuenta.CORRIENTE,
                    new BigDecimal("840.10"), "EUR", EstadoCuenta.ACTIVA, LocalDate.of(2021, 7, 1)),
            new Cuenta("0002-0003-03", "Luis Martínez", TipoCuenta.AHORROS,
                    new BigDecimal("15200.00"), "EUR", EstadoCuenta.ACTIVA, LocalDate.of(2018, 11, 22)),
            new Cuenta("0003-0004-04", "Carmen Ruiz", TipoCuenta.CORRIENTE,
                    new BigDecimal("-120.50"), "EUR", EstadoCuenta.BLOQUEADA, LocalDate.of(2020, 1, 9)),
            new Cuenta("0004-0005-05", "Pedro Sánchez", TipoCuenta.AHORROS,
                    BigDecimal.ZERO, "USD", EstadoCuenta.CERRADA, LocalDate.of(2015, 5, 30)));

    @Override
    public List<Cuenta> buscarTodas() {
        return cuentas;
    }

    @Override
    public List<Cuenta> buscarPorTitular(String titular) {
        String filtro = titular.toLowerCase(Locale.ROOT);
        return cuentas.stream()
                .filter(c -> c.titular().toLowerCase(Locale.ROOT).contains(filtro))
                .toList();
    }

    @Override
    public Optional<Cuenta> buscarPorNumero(String numero) {
        return cuentas.stream().filter(c -> c.numero().equals(numero)).findFirst();
    }
}
