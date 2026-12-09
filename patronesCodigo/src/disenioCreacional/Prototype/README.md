# ¿Qué es "Prototype"?

## Concepto principal

Es un patrón de `diseño creacional` que permite copiar objetos existentes sin que el código dependa de sus clases
concretas.

Básicamente, delega el proceso de clonación a los propios objetos que están siendo clonados. En lugar de crear un objeto
desde cero (instanciándolo con `new` y copiando sus atributos uno por uno desde fuera), el patrón propone una interfaz
común para todos los objetos que soportan la clonación, permitiéndote obtener un duplicado exacto con una simple llamada
a un método (normalmente `clone()`).

![Imagen representativa](../../../../resources/PAT-Prototype.jpeg)

Existen dos formas principales de entender cómo se copian los datos en este patrón:

**1. Copia superficial (*Shallow Copy*):** Se crea un nuevo objeto y se copian los valores de los atributos primitivos. Sin
embargo, si el objeto contiene referencias a otros objetos internos, solo se copia la referencia (ambos apuntan al
mismo objeto en memoria).

**2. Copia profunda (*Deep Copy*):** Se crea un nuevo objeto y se duplican recursivamente todos los objetos internos a
los que hace referencia, garantizando que el clon sea 100% independiente del original.

## ¿Cuándo usarlo?

- Cuando tu código no debe depender de las clases concretas de los objetos que necesitas copiar (por ejemplo, cuando
  recibes objetos a través de una interfaz).
- Cuando crear un objeto desde cero es muy costoso en rendimiento o recursos (ej. requiere consultas a base de datos o
  cálculos pesados) y es más rápido clonar uno ya inicializado.
- Cuando quieres reducir la cantidad de subclases que solo se diferencian en la forma en que inicializan sus objetos
  (usando un registro de prototipos preconfigurados).
- Cuando necesitas duplicar objetos que tienen atributos privados a los que no puedes acceder desde fuera de la clase.

## Estructura

- **Prototipo (Interfaz):** declara los métodos de clonación. En la mayoría de los casos, consiste en un único método
  llamado `clone()`.
- **Prototipos Concretos:** implementan el método de clonación. Además de copiar los datos del objeto original al clon,
  este método puede gestionar casos límite (como clonar objetos vinculados, deshacer dependencias recursivas, etc.).
- **Registro de Prototipos *(Opcional)*:** ofrece una forma sencilla de acceder a prototipos utilizados con frecuencia.
  Almacena un conjunto de objetos preconfigurados listos para ser clonados bajo demanda (como un catálogo o caché).
- **Cliente:** puede producir una copia de cualquier objeto que siga la interfaz del prototipo sin conocer su clase
  concreta.

## Ejercicios

- Tienes pequeños [enunciados](enunciados.md) para practicar este patrón.
- También tienes [diagramas](diagramas.md) para ver el flujo de cada ejercicio.

## Otras formas de implementar Prototype

- **[Constructor de Copia (*Copy Constructor*)](https://refactoring.guru/es/design-patterns/prototype/java/example#example-0):** Define un constructor que recibe como parámetro otra instancia de su misma clase (`public Clase(Clase origen)`), permitiendo copiar manualmente tanto atributos públicos como privados de forma limpia y segura.
- **[Interfaz `Cloneable` nativa (*Object.clone()*)](https://www.digitalocean.com/community/tutorials/prototype-design-pattern-in-java):** Utiliza el mecanismo nativo del lenguaje (como `Cloneable` en Java o `ICloneable` en C#) para duplicar la memoria del objeto directamente, aunque por defecto realiza solo una copia superficial y requiere sobrescribir el método para evitar errores.
- **[Copia Profunda mediante Serialización (*Serialization Deep Copy*)](https://www.baeldung.com/java-deep-copy#2-using-java-serialization):** Convierte el objeto completo en un flujo de bytes (o formato JSON/binario) y lo vuelve a reconstruir en memoria, logrando clonar automáticamente jerarquías complejas y anidadas sin escribir código manual por cada atributo.
- **[Registro de Prototipos (*Prototype Registry / Cache*)](https://refactoring.guru/es/design-patterns/prototype/java/example#example-1):** Centraliza un diccionario o caché con instancias base ya preconfiguradas bajo una clave, permitiendo al cliente solicitar clones listos para usar sin tener que instanciar ni conocer las clases originales.
- **[Herencia Prototípica (*Prototypal Inheritance / Object.create*)](https://developer.mozilla.org/es/docs/Web/JavaScript/Guide/Inheritance_and_the_prototype_chain):** Enfoque propio de lenguajes dinámicos como JavaScript, donde los objetos no se clonan desde clases, sino que heredan y delegan propiedades directamente desde otro objeto existente que actúa como su prototipo.

## Recursos

- [Prototype by Refactoring.guru](https://refactoring.guru/es/design-patterns/prototype)
- [Prototype Design Pattern by DigitalOcean](https://www.digitalocean.com/community/tutorials/prototype-design-pattern-in-java)