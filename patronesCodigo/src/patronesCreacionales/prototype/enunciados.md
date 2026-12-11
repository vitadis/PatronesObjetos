# 3 Ejercicios Prácticos: Patrón Prototype

Aplica el patrón `Prototype` en los siguientes escenarios para clonar objetos complejos sin acoplar tu código a sus clases concretas, dominando tanto la clonación directa (diferenciando entre **Copia Superficial** y **Copia Profunda**) como el uso de un **Registro de Prototipos** (*Prototype Registry*).

### 1. Editor de Documentos y Plantillas Base (Clonación Directa y Shallow vs. Deep Copy)

Estás desarrollando una aplicación de edición de documentos colaborativos. Los usuarios pueden duplicar cualquier elemento del lienzo (como `Texto`, `Imagen` o `Tabla`) para reutilizar su formato, estilos y metadatos sin tener que configurarlos desde cero.

Cada elemento hereda de una clase base o implementa una interfaz común, pero contiene atributos privados (como el ID interno de renderizado o historial de versiones) y referencias a objetos mutables (como un objeto `Estilo` con fuente, color y márgenes, o una lista de `Etiquetas`).

Diseña una solución utilizando **Clonación Directa** mediante una interfaz `ElementoGrafico` con el método `clonar()` para duplicar elementos heterogéneos desde el cliente sin conocer su clase concreta.

**Ten en cuenta:**
- Define una interfaz `ElementoGrafico` con el método `clonar()` y créala en al menos dos clases concretas (`DocumentoTexto` y `TablaDatos`).
- Implementa un constructor de copia en cada clase concreta para poder duplicar sus atributos privados de forma limpia.
- Demuestra en el código cliente cómo se comporta una **Copia Superficial (*Shallow Copy*)** frente a una **Copia Profunda (*Deep Copy*)** al modificar el objeto `Estilo` del clon (por ejemplo, cambiando el color de fuente del clon y verificando que el original no se vea afectado).
- Explica qué problema ocurriría si el cliente intentara copiar los objetos manualmente desde fuera usando `new` y getters.

### 2. Generador de Oleadas de Enemigos en un Videojuego (Registro de Prototipos)

En un videojuego de estrategia en tiempo real (RTS), generar enemigos desde cero durante la partida es muy costoso porque requiere cargar modelos 3D, texturas, árboles de comportamiento de IA y tablas de estadísticas desde disco.

Además, existen múltiples variantes preconfiguradas de enemigos (por ejemplo: *Orco Básico*, *Orco Berserker*, *Arquero Élfico*, *Dragón Jefe*) y crear una subclase distinta para cada combinación de equipamiento y estadísticas dispararía la complejidad del código.

Diseña una solución utilizando un **Registro de Prototipos (*Prototype Registry*)** que almacene instancias base ya inicializadas al arrancar el nivel y permita generar nuevas oleadas clonando y personalizando ligeramente cada unidad.

**Ten en cuenta:**
- Define la interfaz `EnemigoPrototype` con el método `clonar()` y una clase base `Enemigo` con atributos como `nombre`, `vida`, `ataque`, `posicion` y una lista mutable de `habilidades`.
- Crea la clase `RegistroEnemigos` (caché/catálogo) con métodos para registrar prototipos bajo una clave (`registrarPrototipo(clave, enemigo)`) y obtener copias listas para usar (`obtenerClon(clave)`).
- Al iniciar la partida, precarga los prototipos base en el registro. Luego, genera una oleada de 5 enemigos clonándolos desde el registro y asignándoles distintas coordenadas `(x, y)` y nombres únicos.
- Explica por qué este enfoque es preferible a crear una jerarquía de herencia con subclases como `OrcoConHachaFuegoNivel2` o instanciar cada enemigo con `new` en mitad del combate.

### 3. Configurador de Entornos Cloud y Microservicios (Registro + Personalización Profunda)

Una plataforma DevOps permite desplegar infraestructuras en la nube. Configurar un servidor virtual desde cero implica definir decenas de parámetros técnicos: sistema operativo, reglas de firewall, variables de entorno, volúmenes de almacenamiento y políticas de red.

Los equipos de desarrollo suelen partir de arquitecturas base estandarizadas (como *Microservicio Node.js*, *Base de Datos PostgreSQL* o *Worker de Procesamiento*) almacenadas en un catálogo corporativo, pero necesitan clonarlas y adaptar ciertos detalles (como el puerto, el nombre del host o añadir variables de entorno específicas) antes de lanzar el despliegue.

Diseña una solución combinando un **Registro de Prototipos** con **Copia Profunda (*Deep Copy*)** para garantizar que la personalización de un entorno desplegado nunca altere la plantilla maestra del catálogo ni otros entornos clonados previamente.

**Ten en cuenta:**
- Implementa la clase `ConfiguracionServidor` con objetos internos mutables (`RedConfig` y un diccionario/mapa de `variablesEntorno`) e implementa su método `clonar()` asegurando una copia profunda de todas sus estructuras internas.
- Crea un `CatalogoInfraestructura` que almacene las plantillas maestras preconfiguradas y devuelva clones aislados mediante un método `crearDesdePlantilla(nombrePlantilla)`.
- Simula el despliegue de dos entornos basados en la misma plantilla (`"api-produccion"`): uno para el equipo de *Pagos* y otro para *Usuarios*. Modifica las variables de entorno y la IP en cada clon y verifica que la plantilla original en el catálogo permanece intacta.
- Indica cómo permitirías a un usuario guardar su entorno recién personalizado como una nueva plantilla reutilizable dentro del catálogo en tiempo de ejecución.

---

**Objetivo:** Resolver los tres ejercicios identificando correctamente cuándo aplicar la Clonación Directa (duplicar objetos polimórficos evitando acoplamiento y respetando la encapsulación mediante *Deep Copy*) y cuándo el Registro de Prototipos (centralizar instancias preconfiguradas y costosas de crear para clonarlas y personalizarlas bajo demanda).