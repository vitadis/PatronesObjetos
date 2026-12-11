# ¿Qué es "Singleton"?

## Concepto principal

Es un patrón de `diseño creacional` que garantiza que una clase tenga una **única instancia** en toda la aplicación y proporciona un punto de acceso global a ella.

Básicamente, resuelve dos problemas al mismo tiempo: asegura que no se puedan crear múltiples copias de un recurso compartido (como una conexión a base de datos o un gestor de configuración) y ofrece una forma universal de acceder a esa única instancia desde cualquier parte del código, protegiéndola para que nadie pueda sobrescribirla.

![Imagen representativa](../../../../resources/PAT-Singleton.jpeg)

Existen dos enfoques principales para implementarlo según el momento en que se crea la instancia y si el entorno es multihilo:

**1. Inicialización Perezosa (*Lazy Initialization*):** La instancia no se crea al arrancar el programa, sino la primera vez que alguien solicita `getInstance()`. Ahorra memoria y recursos si el objeto nunca llega a utilizarse, aunque en entornos concurrentes requiere sincronización (*Thread-Safe* / *Double-Checked Locking*) para evitar que dos hilos creen dos instancias simultáneamente.

**2. Inicialización Temprana o mediante Enum (*Eager Initialization*):** La instancia se crea en el momento en que se carga la clase en memoria (antes de que nadie la pida). Es mucho más sencilla de implementar y es segura frente a múltiples hilos por defecto, pero consume recursos desde el inicio aunque no se use.

## ¿Cuándo usarlo?

- Cuando una clase en tu programa debe tener exactamente una sola instancia disponible para todos los clientes (ej. una única conexión compartida a una base de datos o un sistema de registro de logs).
- Cuando necesitas un control más estricto sobre variables globales, asegurando que el objeto se inicialice una sola vez y no pueda ser reemplazado accidentamente desde otra parte del código.
- Cuando gestionar el acceso a un recurso físico o compartido (como una cola de impresión, un archivo de configuración en disco o un gestor de caché) requiere centralizar las peticiones en un solo punto.

## Estructura

- **Singleton:** declara el método estático `getInstance()` (o `obtenerInstancia()`) que devuelve siempre la misma instancia de su propia clase.
- **Constructor Privado:** el constructor del Singleton debe estar oculto (`private`) para impedir que otras clases puedan invocar el operador `new` y crear copias adicionales.
- **Atributo Estático Privado:** almacena la referencia única a la propia instancia creada internamente por la clase.
- **Cliente:** accede al objeto exclusivamente llamando al método estático `Singleton.getInstance()`, sin saber ni preocuparse de si la instancia ya existía o se acaba de crear.

## Ejercicios

- Tienes pequeños [enunciados](enunciados.md) para practicar este patrón.
- También tienes [diagramas](diagramas.md) para ver el flujo de cada ejercicio.

## Otras formas de implementar Singleton

- **[Inicialización Temprana (*Eager Initialization*)](https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples#1-eager-initialization):** Crea la instancia única en el momento en que la clase se carga en memoria, antes de que nadie la solicite.
- **[Bloque Estático (*Static Block Initialization*)](https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples#2-static-block-initialization):** Igual que la inicialización temprana, pero instancia el objeto dentro de un bloque `static` para poder capturar y manejar excepciones durante su creación.
- **[Inicialización Perezosa (*Lazy Initialization*)](https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples#3-lazy-initialization):** Retrasa la creación del objeto hasta la primera llamada a `getInstance()`, ahorrando recursos si nunca se usa (no segura en entornos multihilo).
- **[Singleton Seguro en Hilos (*Thread-Safe Singleton*)](https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples#4-thread-safe-singleton):** Sincroniza el método `getInstance()` completo para evitar duplicados en concurrencia, aunque penaliza el rendimiento en cada llamada posterior.
- **[Bloqueo de Doble Comprobación (*Double-Checked Locking*)](https://refactoring.guru/es/design-patterns/singleton/java/example#example-2):** Verifica si la instancia es `null` dos veces (antes y dentro de un bloque sincronizado) para bloquear el hilo únicamente la primera vez que se crea el objeto.
- **[Bill Pugh Singleton (*Static Inner Class*)](https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples#5-bill-pugh-singleton-implementation):** Delega la creación a una clase interna estática que la JVM solo carga cuando se invoca `getInstance()`, logrando inicialización perezosa y seguridad en hilos sin usar `synchronized`.
- **[Singleton mediante `Enum`](https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples#6-enum-singleton):** Implementa el patrón usando un enumerado de un solo valor, delegando en el propio lenguaje la unicidad y la protección contra serialización y reflexión.

## Recursos

- [Singleton by Refactoring.guru](https://refactoring.guru/es/design-patterns/singleton)
- [Java Singleton Design Pattern by DigitalOcean](https://www.digitalocean.com/community/tutorials/java-singleton-design-pattern-best-practices-examples)

