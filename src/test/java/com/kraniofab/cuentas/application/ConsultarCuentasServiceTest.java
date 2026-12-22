package com.kraniofab.cuentas.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.kraniofab.cuentas.application.port.out.CuentaRepositoryPort;
import com.kraniofab.cuentas.application.service.ConsultarCuentasService;
import com.kraniofab.cuentas.domain.exception.CuentaNoEncontradaException;
import com.kraniofab.cuentas.domain.model.Cuenta;
import com.kraniofab.cuentas.domain.model.EstadoCuenta;
import com.kraniofab.cuentas.domain.model.TipoCuenta;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;

/** Test unitario puro: no arranca Quarkus, usa un puerto de salida falso. */
class ConsultarCuentasServiceTest {

    private static final Cuenta CUENTA = new Cuenta("1", "Ana", TipoCuenta.AHORROS,
            BigDecimal.TEN, "EUR", EstadoCuenta.ACTIVA, LocalDate.of(2020, 1, 1));

    private final CuentaRepositoryPort repoFalso = new CuentaRepositoryPort() {
        public List<Cuenta> buscarTodas() { return List.of(CUENTA); }
        public List<Cuenta> buscarPorTitular(String t) { return List.of(CUENTA); }
        public Optional<Cuenta> buscarPorNumero(String n) {
            return "1".equals(n) ? Optional.of(CUENTA) : Optional.empty();
        }
    };

    private final ConsultarCuentasService servicio = new ConsultarCuentasService(repoFalso);

    @Test
    void listaTodasLasCuentas() {
        assertEquals(1, servicio.listarCuentas().size());
    }

    @Test
    void obtienePorNumero() {
        assertEquals("Ana", servicio.obtenerPorNumero("1").titular());
    }

    @Test
    void lanzaExcepcionSiNoExiste() {
        assertThrows(CuentaNoEncontradaException.class, () -> servicio.obtenerPorNumero("999"));
    }
}
