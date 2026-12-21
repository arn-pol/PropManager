# PropManager — ERP y CRM Inmobiliario en Java

**PropManager** es una aplicación de consola desarrollada en **Java puro** (exclusivamente librería estándar del JDK, sin frameworks ni dependencias externas) para gestionar la operativa diaria de una agencia inmobiliaria: clientes, agentes, cartera de inmuebles, visitas y contratos.

Proyecto diseñado como pieza de portfolio orientada a demostrar fundamentos sólidos de programación orientada a objetos, arquitectura en capas, validaciones de negocio y manejo limpio de excepciones.

---

## Funcionalidades principales (MVP)

- **Gestión de Clientes (CRUD completo):** alta, listado, búsqueda por ID, actualización y baja con control de presupuesto máximo (`BigDecimal`).
- **Gestión de Agentes (CRUD completo):** alta, listado, búsqueda por ID, actualización y baja con código de agente único y porcentaje de comisión.
- **Gestión de Inmuebles (CRUD completo + filtros):** alta con asignación de agente, listado, búsqueda por ID, actualización, baja y filtros por **tipo de inmueble**, **rango de precio** (`BigDecimal`) y **estado**.
- **Gestión de Visitas:** programación de visitas vinculando cliente, inmueble y agente (`LocalDateTime`), listado general y filtrado por cliente o por inmueble.
- **Gestión de Contratos:** formalización de contratos de **venta** o **alquiler** (`LocalDate`) con reglas de negocio automáticas:
  - Una `VENTA` cambia automáticamente el inmueble a estado `VENDIDO`.
  - Un `ALQUILER` cambia automáticamente el inmueble a estado `ALQUILADO`.
  - Impide crear contratos sobre inmuebles que ya estén vendidos o alquilados.
- **Datos de prueba precargados:** al arrancar, `Main.java` carga 2 agentes, 2 clientes y 3 inmuebles para probar el sistema de inmediato.

---

## Arquitectura del proyecto

```text
erp-inmobiliario/
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── modelo/
    │   ├── Persona.java        (clase base abstracta)
    │   ├── Cliente.java
    │   ├── Agente.java
    │   ├── Inmueble.java
    │   ├── Visita.java
    │   ├── Contrato.java
    │   └── enums/
    │       ├── TipoInmueble.java
    │       ├── EstadoInmueble.java
    │       └── TipoOperacion.java
    ├── servicio/
    │   ├── ClienteServicio.java
    │   ├── AgenteServicio.java
    │   ├── InmuebleServicio.java
    │   ├── VisitaServicio.java
    │   └── ContratoServicio.java
    ├── ui/
    │   ├── MenuPrincipal.java
    │   ├── MenuClientes.java
    │   ├── MenuAgentes.java
    │   ├── MenuInmuebles.java
    │   ├── MenuVisitas.java
    │   └── MenuContratos.java
    ├── util/
    │   ├── Entrada.java        (lectura segura con Scanner)
    │   └── Validador.java
    └── excepciones/
        └── DatoInvalidoException.java
```

### Decisiones técnicas destacadas
- **Separación estricta de responsabilidades:** `modelo/` y `servicio/` no usan `System.out` ni `Scanner`; toda interacción por consola se concentra en `ui/` y `util/Entrada.java`.
- **Precisión monetaria y temporal:** uso de `BigDecimal` para precios, presupuestos y comisiones, y `java.time` (`LocalDate`, `LocalDateTime`) para fechas.
- **Almacenamiento en memoria:** `ArrayList` encapsulados dentro de cada clase de `servicio/` con IDs enteros autoincrementales.
- **Manejo de errores de dominio:** excepción personalizada `DatoInvalidoException` lanzada desde validadores/servicios y capturada de forma segura en los menús.

---

## Requisitos, compilación y ejecución

### Requisitos
- JDK 11 o superior instalado y disponible en el `PATH`.

### Compilar y ejecutar
Desde la carpeta `erp-inmobiliario/`:

```bash
javac -encoding UTF-8 -d bin -sourcepath src src/Main.java
java -cp bin Main
```
