
# 3 Ejercicios Prácticos: Patrón Builder

Aplica el patrón `Builder` en los siguientes escenarios para desacoplar la construcción de objetos complejos de su representación final, dominando tanto la variante moderna (*Fluent Interface*) como la variante clásica (con Interfaz y Director).

### 1. Constructor de Consultas HTTP / API Request (Builder Moderno)

Estás desarrollando una librería cliente para consumir APIs REST. Actualmente, la clase `HttpRequest` tiene 6 constructores sobrecargados (constructores telescópicos) porque una petición requiere obligatoriamente una `url` y un `metodo` (GET, POST, etc.), pero puede incluir opcionalmente `headers`, `queryParams`, `body`, `timeout` y `reintentos`.

Diseña una solución utilizando el **Builder Moderno (*Fluent Interface*)** sin interfaz ni Director para construir instancias inmutables de `HttpRequest`.

**Ten en cuenta:**
- Los parámetros obligatorios (`url` y `metodo`) deben exigirse al inicializar el builder, mientras que los opcionales se configuran mediante métodos encadenados (`.conHeader()`, `.conTimeout()`, etc.).
- El objeto resultante `HttpRequest` debe ser inmutable (sin setters públicos).
- Implementa una validación dentro del método `.build()` (por ejemplo: lanzar un error si una petición `GET` intenta incluir un `body`).
- Explica qué problema concreto resuelve este enfoque frente al uso de múltiples constructores o de un constructor vacío con setters tradicionales.

### 2. Ensamblaje de PCs Gamer y su Ficha Técnica (Builder Clásico)

Una tienda de informática especializada arma ordenadores a medida (`PC`) y, junto con cada equipo entregado, genera automáticamente un documento detallado con las especificaciones, garantías y guía de mantenimiento de sus componentes (`FichaTecnica`).

Ambos productos se construyen siguiendo exactamente la misma secuencia de pasos (instalar placa base, procesador, RAM, tarjeta gráfica, almacenamiento y fuente de poder), pero el resultado en cada caso es completamente distinto: un objeto de hardware configurado y un documento de texto estructurado.

Diseña una estructura utilizando el **Builder Clásico** (con interfaz común y `Director`) que permita fabricar gamas predefinidas (ej. *PC Oficina* y *PC Gamer Ultra*) junto con sus respectivas fichas técnicas.

**Ten en cuenta:**
- Define una interfaz `PCBuilder` con los pasos comunes de construcción y el método `reset()`.
- Implementa dos builders concretos: `ComputadoraBuilder` y `FichaTecnicaBuilder`.
- Los productos finales (`PC` y `FichaTecnica`) **no** deben compartir una misma interfaz o clase padre, y cada builder debe tener su propio método `getResult()`.
- Crea una clase `Director` con métodos para ensamblar configuraciones estándar reutilizando la misma receta para ambos builders.
- Explica por qué el método `getResult()` suele colocarse en los builders concretos y no en la interfaz `PCBuilder`.

### 3. Generador de Reportes Empresariales Multi-formato (Director + Builders)

Un sistema de analítica financiera necesita exportar los resultados mensuales de ventas (título, resumen ejecutivo, tabla de métricas y conclusiones) en tres formatos distintos: **PDF**, **HTML** y **Markdown**.

El orden y la estructura lógica del reporte siempre son los mismos, pero la sintaxis y el resultado visual cambian por completo según el formato de salida. Además, algunos clientes avanzados del sistema necesitan construir reportes personalizados saltándose secciones sin pasar por una plantilla fija.

Diseña una solución utilizando el **Builder Clásico** para soportar tanto la generación estandarizada mediante un `Director` como la construcción personalizada directa por parte del cliente.

**Ten en cuenta:**
- Define la interfaz `ReporteBuilder` y los tres builders concretos (`PdfReporteBuilder`, `HtmlReporteBuilder`, `MarkdownReporteBuilder`).
- Implementa un `Director` capaz de generar dos plantillas predefinidas: `construirReporteEjecutivo()` (solo título y resumen) y `construirReporteCompleto()` (todas las secciones).
- Muestra en el código cliente cómo se puede reutilizar un mismo `Director` cambiando el builder inyectado, y cómo un cliente puede usar directamente un builder concreto sin pasar por el `Director`.
- Indica cómo añadirías soporte para exportar a **JSON** sin modificar el código del `Director` ni de los builders existentes.

---

**Objetivo:** Resolver los tres ejercicios identificando correctamente cuándo aplicar el Builder Moderno (evitar constructores telescópicos y garantizar inmutabilidad) y cuándo el Builder Clásico (crear múltiples representaciones independientes con una misma secuencia de pasos orquestada por un Director).