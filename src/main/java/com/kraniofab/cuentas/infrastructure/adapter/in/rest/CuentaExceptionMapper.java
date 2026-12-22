package com.kraniofab.cuentas.infrastructure.adapter.in.rest;

import com.kraniofab.cuentas.domain.exception.CuentaNoEncontradaException;
import com.kraniofab.cuentas.infrastructure.adapter.in.rest.dto.ErrorResponse;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

public class CuentaExceptionMapper {

    @ServerExceptionMapper
    public Response cuentaNoEncontrada(CuentaNoEncontradaException e) {
        return Response.status(Response.Status.NOT_FOUND)
                .type(MediaType.APPLICATION_JSON)
                .entity(new ErrorResponse(404, e.getMessage()))
                .build();
    }
}
