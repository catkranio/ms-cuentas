package com.kraniofab.cuentas.application.service;

import com.kraniofab.cuentas.application.port.in.ConsultarCuentasUseCase;
import com.kraniofab.cuentas.application.port.out.CuentaRepositoryPort;
import com.kraniofab.cuentas.domain.exception.CuentaNoEncontradaException;
import com.kraniofab.cuentas.domain.model.Cuenta;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;

@ApplicationScoped
public class ConsultarCuentasService implements ConsultarCuentasUseCase {

    private final CuentaRepositoryPort repositorio;

    public ConsultarCuentasService(CuentaRepositoryPort repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public List<Cuenta> listarCuentas() {
        return repositorio.buscarTodas();
    }

    @Override
    public List<Cuenta> buscarPorTitular(String titular) {
        return repositorio.buscarPorTitular(titular);
    }

    @Override
    public Cuenta obtenerPorNumero(String numero) {
        return repositorio.buscarPorNumero(numero)
                .orElseThrow(() -> new CuentaNoEncontradaException(numero));
    }
}
