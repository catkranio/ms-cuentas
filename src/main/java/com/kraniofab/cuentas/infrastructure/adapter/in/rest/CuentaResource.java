package com.kraniofab.cuentas.infrastructure.adapter.in.rest;

import com.kraniofab.cuentas.application.port.in.ConsultarCuentasUseCase;
import com.kraniofab.cuentas.infrastructure.adapter.in.rest.dto.CuentaResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

/**
 * Adaptador de entrada REST.
 */
@Path("/cuentas")
@Produces(MediaType.APPLICATION_JSON)
@Tag(name = "Cuentas", description = "Consulta de cuentas bancarias")
public class CuentaResource {

    private final ConsultarCuentasUseCase consultarCuentas;

    public CuentaResource(ConsultarCuentasUseCase consultarCuentas) {
        this.consultarCuentas = consultarCuentas;
    }

    @GET
    @Operation(summary = "Lista las cuentas; permite filtrar por titular")
    public List<CuentaResponse> listar(@QueryParam("titular") String titular) {
        var cuentas = (titular == null || titular.isBlank())
                ? consultarCuentas.listarCuentas()
                : consultarCuentas.buscarPorTitular(titular);
        return cuentas.stream().map(CuentaResponse::desde).toList();
    }

    @GET
    @Path("/{numero}")
    @Operation(summary = "Obtiene una cuenta por su número")
    public CuentaResponse obtener(@PathParam("numero") String numero) {
        return CuentaResponse.desde(consultarCuentas.obtenerPorNumero(numero));
    }
}
