# cuentas-kraniofab

Servicio Quarkus con **arquitectura hexagonal** para consultar cuentas bancarias.

## Estructura

```
com.kraniofab.cuentas
├── domain                      # Núcleo: modelo y excepciones (sin frameworks)
├── application
│   ├── port.in                 # Puertos de entrada (casos de uso)
│   ├── port.out                # Puertos de salida (repositorio)
│   └── service                 # Implementación de los casos de uso
└── infrastructure
    └── adapter
        ├── in.rest             # Adaptador REST (JAX-RS)
        └── out.persistence     # Adaptador de persistencia (en memoria)
```

La dependencia siempre apunta hacia dentro: infraestructura → aplicación → dominio.

## Ejecutar

```
mvn quarkus:dev
mvn test
```

## Endpoints

| Método | Ruta                      | Descripción                          |
|--------|---------------------------|--------------------------------------|
| GET    | `/cuentas`                | Lista todas las cuentas              |
| GET    | `/cuentas?titular=ana`    | Filtra por titular (parcial)         |
| GET    | `/cuentas/{numero}`       | Detalle de una cuenta (404 si no hay)|

Documentación: http://localhost:8080/q/swagger-ui
