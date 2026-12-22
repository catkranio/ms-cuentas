package com.kraniofab.cuentas.application.port.in;

import com.kraniofab.cuentas.domain.model.Cuenta;
import java.util.List;

/**
 * Puerto de entrada: casos de uso de consulta de cuentas.
 */
public interface ConsultarCuentasUseCase {

    List<Cuenta> listarCuentas();

    List<Cuenta> buscarPorTitular(String titular);

    Cuenta obtenerPorNumero(String numero);
}
