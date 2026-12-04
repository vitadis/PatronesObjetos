# 10 Ejercicios Prácticos: Patrón Factory Method

Aplica el patrón `Factory Method` en los siguientes escenarios para desacoplar el producto principal de los servicios externos, permitiendo que el sistema crezca o cambie de proveedor sin modificar la lógica central.

### 1. Pasarela de Pagos de un E-commerce
Tu tienda online (el producto) actualmente procesa todos los cobros directamente a través de Stripe. El negocio está creciendo y necesita soportar PayPal y MercadoPago, además de estar preparado para añadir pagos con criptomonedas el próximo trimestre. Diseña la estructura para que el flujo de compra (`checkout`) no tenga que modificarse cada vez que se agregue o elimine una pasarela.

### 2. Sistema de Notificaciones Multicanal
Una aplicación de gestión de tareas envía recordatorios a los usuarios. Inicialmente solo enviaba correos electrónicos, pero ahora los usuarios pueden elegir recibir sus alertas por SMS, WhatsApp o notificaciones Push. Implementa una fábrica que entregue el canal de envío adecuado según las preferencias del usuario, sin que el gestor de tareas sepa cómo funciona cada API por dentro.

### 3. Logística y Envíos Internacionales
Tienes una plataforma de ventas que gestiona envíos locales mediante transporte terrestre (camiones). Al expandirte a otros países, necesitas integrar envíos marítimos y aéreos. Crea el diseño necesario para calcular tarifas y generar etiquetas de envío independientemente del medio de transporte utilizado.

### 4. Exportador de Reportes Financieros
Un software de contabilidad genera balances mensuales. Actualmente exporta los datos exclusivamente en formato PDF, pero los clientes empresariales exigen poder descargarlos en Excel (`.xlsx`) y CSV. Refactoriza el módulo de exportación para que el generador de reportes delegue la creación del archivo final a una fábrica según el formato solicitado.

### 5. Autenticación de Usuarios (Login)
Tu aplicación web valida usuarios mediante correo y contraseña tradicional en tu base de datos. Para mejorar la conversión, necesitas permitir el inicio de sesión con Google, GitHub y Apple. Estructura el módulo de autenticación para que el sistema principal reciba un token de sesión válido sin importarle qué proveedor verificó la identidad.

### 6. Almacenamiento en la Nube
Una aplicación de edición de fotos guarda los archivos de los usuarios en el disco duro del servidor local. Debido al alto tráfico, vas a migrar el almacenamiento a AWS S3, pero quieres mantener la opción de usar Google Cloud Storage o el almacenamiento local para entornos de prueba. Implementa la solución para guardar y recuperar archivos de forma transparente.

### 7. Generador de Enemigos en un Videojuego
Estás desarrollando un juego de supervivencia. En el nivel 1 (Bosque) aparecen lobos y osos; en el nivel 2 (Desierto) aparecen escorpiones y serpientes. Crea un motor de generación de niveles (`Spawner`) que cree las amenazas correspondientes al entorno actual sin llenar el código principal del juego de condicionales `if/else`.

### 8. Conectores de Bases de Datos
Estás construyendo un microservicio que hoy lee y escribe datos en PostgreSQL. Sin embargo, algunos clientes que compren tu software querrán instalarlo usando MySQL o MongoDB. Diseña la capa de acceso a datos para que la lógica de negocio ejecute consultas sin acoplarse al motor de base de datos subyacente.

### 9. Sistemas de Facturación Electrónica por País
Tu software SaaS opera en España y ahora va a lanzarse en México y Argentina. Cada país tiene una agencia tributaria distinta con reglas y formatos XML diferentes para emitir facturas legales. Crea una arquitectura donde el módulo de ventas emita una factura válida delegando los requisitos fiscales a una fábrica regional.

### 10. Reproductor Multimedia Universal
Estás programando un reproductor de medios que actualmente solo soporta archivos `.mp3`. Necesitas actualizarlo para que reproduzca video en `.mp4` y streaming en vivo mediante protocolos HLS. Implementa el patrón para que la interfaz del reproductor (play, pause, stop) funcione igual sin importar qué decodificador se esté instanciando por debajo.