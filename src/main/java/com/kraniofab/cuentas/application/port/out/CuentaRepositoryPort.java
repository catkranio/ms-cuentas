package com.kraniofab.cuentas.application.port.out;

import com.kraniofab.cuentas.domain.model.Cuenta;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida: acceso a las cuentas almacenadas.
 */
public interface CuentaRepositoryPort {

    List<Cuenta> buscarTodas();

    List<Cuenta> buscarPorTitular(String titular);

    Optional<Cuenta> buscarPorNumero(String numero);
}
