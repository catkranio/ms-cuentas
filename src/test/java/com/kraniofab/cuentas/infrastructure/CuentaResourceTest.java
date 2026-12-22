package com.kraniofab.cuentas.infrastructure;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

@QuarkusTest
class CuentaResourceTest {

    @Test
    void listaTodasLasCuentas() {
        given().when().get("/cuentas")
                .then().statusCode(200).body("$", hasSize(5));
    }

    @Test
    void filtraPorTitular() {
        given().queryParam("titular", "ana")
                .when().get("/cuentas")
                .then().statusCode(200).body("$", hasSize(2));
    }

    @Test
    void obtienePorNumero() {
        given().when().get("/cuentas/0002-0003-03")
                .then().statusCode(200).body("titular", equalTo("Luis Martínez"));
    }

    @Test
    void devuelve404SiNoExiste() {
        given().when().get("/cuentas/no-existe")
                .then().statusCode(404).body("estado", equalTo(404));
    }
}
