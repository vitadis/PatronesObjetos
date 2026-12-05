# 3 Ejercicios Prácticos: Patrón Factory Method

Aplica el patrón `Factory Method` en los siguientes escenarios para desacoplar el producto principal de los servicios externos, permitiendo que el sistema crezca o cambie de proveedor sin modificar la lógica central.

### 1. Pasarela de Pagos de un E-commerce

Tu tienda online (el producto) actualmente procesa todos los cobros directamente a través de Stripe. El negocio está creciendo y necesita soportar PayPal y MercadoPago, además de estar preparado para añadir pagos con criptomonedas el próximo trimestre. Diseña la estructura para que el flujo de compra (`checkout`) no tenga que modificarse cada vez que se agregue o elimine una pasarela.

### 2. Gestión de Departamentos y Documentación

Una empresa tiene diferentes departamentos: Marketing, Contabilidad y Recursos Humanos.

Cada departamento tiene sus propias responsabilidades:
- Marketing genera campañas y documentos publicitarios.
- Contabilidad gestiona facturas y balances.
- Recursos Humanos gestiona empleados y genera contratos.

La empresa quiere incorporar distintos formatos de documentación: PDF, Word, Excel y Canva.

Diseña una estructura utilizando `Factory Method` en la que la clase `Departamento` sea la clase creadora y cada departamento concreto decida qué tipo de documentación generar.

**Ten en cuenta:**
- La clase `Departamento` debe tener otras funcionalidades además del método fábrica.
- El método `crearDocumentacion()` debe establecer un contrato para las subclases.
- Los productos concretos deben implementar una interfaz común `Documentacion`.
- Explica la diferencia entre utilizar un método fábrica que devuelve un producto y almacenar el producto en un atributo con sus correspondientes getters y setters.
- ¿Cómo incorporarías un nuevo departamento sin modificar los existentes?

### 3. Sistema de Notificaciones Multicanal

Una aplicación de gestión de tareas envía recordatorios a los usuarios. Inicialmente solo enviaba correos electrónicos, pero ahora los usuarios pueden elegir recibir sus alertas por SMS, WhatsApp o notificaciones Push.

Diseña una solución utilizando `Factory Method` para que el gestor de tareas pueda enviar notificaciones sin conocer cómo funciona cada servicio externo.

**Ten en cuenta:**
- Define una interfaz común `Notificacion`.
- Implementa los productos concretos: `Email`, `SMS`, `WhatsApp` y `Push`.
- Define una clase creadora y sus correspondientes creadores concretos.
- Explica cómo se podría incorporar un nuevo canal de notificación sin modificar el gestor de tareas.
- Indica dónde realizarías la selección del canal que debe utilizarse.

---

**Objetivo:** Resolver los tres ejercicios identificando correctamente el producto, los productos concretos, la clase creadora, los creadores concretos y las ventajas de aplicar Factory Method.