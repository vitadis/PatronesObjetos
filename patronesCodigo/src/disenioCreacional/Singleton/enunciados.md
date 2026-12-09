# 3 Ejercicios Prácticos: Patrón Singleton

Aplica el patrón `Singleton` en los siguientes escenarios para garantizar una única instancia global de recursos compartidos, dominando tanto la **Inicialización Temprana (*Eager*)** como la **Inicialización Perezosa Segura en Hilos (*Lazy Thread-Safe*)**.

### 1. Gestor Centralizado de Configuración de Aplicación (Inicialización Temprana / Eager)

Estás desarrollando una aplicación empresarial que lee parámetros críticos al arrancar (URL de la API, entorno de ejecución `PROD`/`DEV`, idioma por defecto y límite de peticiones). Decenas de módulos distintos necesitan consultar estos valores constantemente.

Si cada módulo leyera el archivo de configuración por su cuenta, se desperdiciaría memoria y se generarían inconsistencias si un módulo cambiara un parámetro en tiempo de ejecución sin que los demás se enteraran.

Diseña una solución utilizando **Singleton con Inicialización Temprana (*Eager Initialization*)** para centralizar la configuración en una única instancia cargada al inicio.

**Ten en cuenta:**
- Crea una clase `ConfiguracionApp` con constructor privado (`private`) y un atributo estático privado que instancie el objeto directamente al cargarse la clase.
- Expón un método estático `getInstance()` que devuelva siempre esa misma referencia.
- Añade métodos para leer y actualizar propiedades (ej. `getPropiedad(clave)` y `setPropiedad(clave, valor)`).
- Demuestra en el código cliente que, al obtener la instancia desde dos clases o módulos distintos y comparar sus referencias (`instancia1 === instancia2`), ambas apuntan exactamente al mismo objeto en memoria y comparten los cambios realizados.
- Explica qué desventaja tendría este enfoque si cargar el archivo de configuración tardara 5 segundos y hubiera ejecuciones del programa que nunca llegaran a consultar la configuración.

### 2. Pool de Conexiones a Base de Datos (Inicialización Perezosa y Thread-Safe)

Un servidor web recibe cientos de peticiones simultáneas de usuarios. Crear una nueva conexión física a la base de datos en cada petición HTTP es extremadamente lento y agotaría rápidamente el límite de conexiones del motor SQL.

Además, el servidor arranca distintos servicios bajo demanda, por lo que el gestor de conexiones solo debe inicializar las conexiones reales cuando el primer servicio intente realizar una consulta, pero garantizando que si dos peticiones llegan en el mismo milisegundo no se creen dos gestores duplicados.

Diseña una solución utilizando **Singleton con Inicialización Perezosa Segura en Hilos (*Lazy Thread-Safe / Double-Checked Locking*)** para administrar un único `DatabaseConnectionPool`.

**Ten en cuenta:**
- Implementa la clase `DatabaseConnectionPool` con constructor privado y un atributo estático inicializado en `null`.
- Implementa el método `getInstance()` aplicando sincronización (bloqueo o *Double-Checked Locking*) para asegurar que, incluso bajo ejecución concurrente con múltiples hilos, la instancia se cree una sola vez.
- Añade métodos simulados como `obtenerConexion()` y `liberarConexion()` que muestren el estado interno del pool.
- Simula en el código cliente el lanzamiento concurrente de varios hilos llamando a `DatabaseConnectionPool.getInstance()` al mismo tiempo y verifica que el mensaje de inicialización del pool solo se imprime una única vez.
- Explica por qué una inicialización perezosa *sin* sincronización fallaría en un servidor web real con múltiples peticiones paralelas.

### 3. Sistema de Registro de Auditoría / Logger Global (Singleton + Extensibilidad)

Un sistema bancario necesita registrar todos los eventos de seguridad y transacciones (depósitos, transferencias, intentos de login fallidos) en un único archivo de auditoría secuencial para evitar que dos procesos escriban a la vez y corrompan el historial.

Sin embargo, el equipo de desarrollo también necesita poder ejecutar pruebas unitarias donde los logs no se escriban en el archivo real de producción, sino que se guarden en memoria o en consola, enfrentándose a uno de los retos clásicos del patrón Singleton: su rigidez al hacer *testing*.

Diseña una solución utilizando el patrón **Singleton** para implementar un `AuditLogger` global, planteando además cómo flexibilizar su diseño para facilitar pruebas aisladas.

**Ten en cuenta:**
- Implementa la clase `AuditLogger` con un contador interno de eventos registrados y un método `registrarEvento(nivel, mensaje)` que formatee la salida con marca de tiempo.
- Asegura que las distintas capas del sistema (`ServicioPagos`, `ServicioAutenticacion`) utilicen la única instancia de `AuditLogger` y mantengan una numeración correlativa continua en los logs.
- Protege la clase frente a posibles rupturas del patrón (por ejemplo, impidiendo que pueda clonarse si implementa clonación o serialización).
- Explica por qué el uso excesivo de Singletons se considera a veces un *antipatrón* en pruebas unitarias y propón cómo permitirías inyectar o reiniciar el estado del `AuditLogger` en un entorno de testing sin comprometer su unicidad en producción.

---

**Objetivo:** Resolver los tres ejercicios identificando correctamente cuándo conviene la Inicialización Temprana (objetos ligeros o imprescindibles desde el arranque), cuándo aplicar Inicialización Perezosa *Thread-Safe* (recursos pesados bajo demanda en entornos concurrentes) y cómo gestionar las limitaciones de acoplamiento y *testing* propias del patrón Singleton.