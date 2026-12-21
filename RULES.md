# Reglas del proyecto: PropManager (ERP y CRM Inmobiliario)

## 1. Contexto y stack
- **Objetivo:** Proyecto de portfolio enfocado en demostrar fundamentos sólidos de Java (nivel 1º de DAM).
- **Stack:** Java puro (sin frameworks, sin librerías externas, sin Maven/Gradle por ahora). Solo librería estándar del JDK.
- **Interfaz:** Solo consola.
- **Almacenamiento actual:** En memoria usando `ArrayList` dentro de cada clase de `servicio/`. No usar arrays de tamaño fijo ni bases de datos en esta fase.
- **Idioma:** Todo el código (paquetes, clases, atributos, métodos, comentarios, Javadoc y textos de consola) debe estar en **español**, salvo palabras reservadas de Java.

## 2. Arquitectura en capas (estricta)
Respeta exactamente la responsabilidad de cada paquete:
- `modelo/`: Solo datos (atributos `private`, constructores, getters, setters, `toString()`). Incluye `modelo/enums/`.
- `servicio/`: Lógica de negocio y almacenamiento temporal con `ArrayList`. Gestiona el CRUD y validaciones de negocio.
- `ui/`: Menús de consola. Solo pide datos usando `util.Entrada`, llama a los servicios, captura excepciones y muestra resultados por pantalla.
- `util/`: Clases de apoyo con métodos estáticos (`Entrada.java` para `Scanner` y `Validador.java` para validaciones).
- `excepciones/`: Excepciones personalizadas de dominio (`DatoInvalidoException.java`).

### Prohibiciones estrictas
- **Prohibido usar `System.out` o `Scanner`** dentro de `modelo/`, `servicio/`, `excepciones/` y `util/Validador.java`.
- `servicio/` nunca imprime mensajes: devuelve objetos, listas o lanza `DatoInvalidoException`.
- `ui/` no contiene lógica de negocio ni manipula directamente los `ArrayList`.

## 3. Estándares de Java
- **Encapsulación:** Todos los atributos de `modelo/` deben ser `private`.
- **Herencia:** `Persona` es clase abstracta; `Cliente` y `Agente` heredan de ella.
- **Tipos de datos:**
  - `BigDecimal` para precios, presupuestos e importes (nunca `double` ni `float`).
  - `LocalDate` para fechas de contratos y `LocalDateTime` para fechas y horas de visitas.
  - `enum` para categorías y estados fijos (`TipoInmueble`, `EstadoInmueble`, `TipoOperacion`).
- **IDs:** Cada clase de `servicio/` genera un identificador `int` autoincremental empezando en `1`.
- **Errores:** Usa `DatoInvalidoException` para entradas o reglas de negocio inválidas. Prohibido dejar bloques `catch` vacíos.
- **Nulos:** Para búsquedas que devuelven varios elementos, devuelve una `ArrayList` vacía (nunca `null`). Para `buscarPorId`, devuelve el objeto o `null` de forma controlada y manejada en `ui/` (o `Optional` si se solicita explícitamente).
- **Documentación:** Añade Javadoc breve en cada clase pública y en los métodos principales de `servicio/`.

## 4. Comportamiento del agente
- **Trabajo incremental:** Implementa solo lo que se pida en cada turno. No añadas clases extra, patrones avanzados (Repository, DTO, Builder, etc.) ni funcionalidades futuras no solicitadas.
- **No romper lo existente:** No cambies nombres de paquetes, clases ni firmas de métodos ya creados sin consultar antes.
- **Código limpio y didáctico:** Métodos cortos, legibles y fáciles de explicar.
