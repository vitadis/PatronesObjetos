# 3 Ejercicios Prácticos: Patrón Abstract Factory

Aplica el patrón `Abstract Factory` en los siguientes escenarios para crear familias de objetos relacionados entre sí, garantizando que los productos de una misma familia sean compatibles sin acoplar el código principal a sus implementaciones concretas.

### 1. Sistema de Interfaces Multiplataforma

Una aplicación necesita ofrecer interfaces gráficas adaptadas a diferentes sistemas operativos: Windows, macOS y Linux.

Cada sistema operativo tiene sus propios componentes visuales:
- Windows utiliza botones y ventanas con su estilo característico.
- macOS utiliza botones y ventanas adaptados a su diseño.
- Linux utiliza botones y ventanas siguiendo su entorno gráfico.

Diseña una estructura utilizando `Abstract Factory` para que la aplicación pueda crear familias de componentes visuales sin conocer sus implementaciones concretas.

**Ten en cuenta:**
- Define las interfaces `Boton` y `Ventana`.
- Implementa los productos concretos para cada sistema operativo.
- Define una interfaz `GUIFactory` que declare los métodos de creación.
- Implementa las fábricas concretas: `WindowsFactory`, `MacOSFactory` y `LinuxFactory`.
- Explica cómo garantizarías que los botones y las ventanas pertenezcan a la misma familia.
- ¿Cómo incorporarías un nuevo sistema operativo sin modificar los productos existentes?

### 2. Gestión de Vehículos de Diferentes Marcas

Una empresa de alquiler de vehículos trabaja con diferentes fabricantes: Toyota, BMW y Mercedes.

Cada fabricante ofrece una familia de vehículos relacionados:
- Toyota fabrica coches y motocicletas.
- BMW fabrica coches y motocicletas.
- Mercedes fabrica coches y furgonetas.

La empresa quiere gestionar estos vehículos sin depender directamente de las clases concretas de cada fabricante.

Diseña una estructura utilizando `Abstract Factory` para que cada fabricante tenga su propia fábrica encargada de crear sus correspondientes vehículos.

**Ten en cuenta:**
- Define las interfaces `Coche`, `Motocicleta` y `Furgoneta`.
- Implementa los productos concretos de cada fabricante.
- Define una interfaz `VehiculoFactory` con los métodos necesarios para crear los vehículos.
- Implementa las fábricas concretas para Toyota, BMW y Mercedes.
- Explica cómo evitarías mezclar vehículos de diferentes fabricantes dentro de una misma familia.
- ¿Qué cambios realizarías para incorporar un nuevo fabricante?

### 3. Sistema de Gestión de Bases de Datos

Una aplicación empresarial necesita trabajar con diferentes sistemas de bases de datos: MySQL, PostgreSQL y MongoDB.

Cada sistema requiere sus propios componentes para realizar las operaciones:
- MySQL utiliza conexiones y comandos específicos.
- PostgreSQL utiliza conexiones y comandos específicos.
- MongoDB utiliza conexiones y consultas específicas.

La aplicación debe poder cambiar de proveedor de base de datos sin modificar la lógica principal que realiza las operaciones de consulta y almacenamiento.

Diseña una estructura utilizando `Abstract Factory` para crear familias de componentes compatibles con cada sistema de bases de datos.

**Ten en cuenta:**
- Define las interfaces `Conexion` y `Comando`.
- Implementa los productos concretos para MySQL, PostgreSQL y MongoDB.
- Define una interfaz `DataBaseFactory` que establezca los métodos de creación.
- Implementa las fábricas concretas: `MySQLFactory`, `PostgreSQLFactory` y `MongoDBFactory`.
- Explica cómo garantizarías que una conexión y sus comandos pertenezcan al mismo sistema de bases de datos.
- ¿Cómo incorporarías un nuevo proveedor sin modificar la lógica principal de la aplicación?

---

**Objetivo:** Resolver los tres ejercicios identificando correctamente las familias de productos, los productos abstractos, los productos concretos, la fábrica abstracta y las fábricas concretas. Comprende cómo `Abstract Factory` permite crear familias de objetos relacionados sin depender de sus implementaciones específicas.