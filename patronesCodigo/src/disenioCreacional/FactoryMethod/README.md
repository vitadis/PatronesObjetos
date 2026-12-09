# ¿Qué es "Factory Method"?

## Concepto principal

Es un patrón de `diseño creacional` que proporciona una `interfaz` para crear objetos en una `superclase`, mientras
permite a las subclases decidir qué tipo de objeto se creará.

Básicamente, permite separar la creación de un objeto de su utilización. Así, si cambia el tipo de producto que
necesitas crear, no tienes que modificar el código que utiliza ese producto.

![Imagen representativa](../../../../resources/PAT-Factory_Method.png)

## ¿Cuándo usarlo?

- Cuando no sabes de antemano qué tipo de objeto necesitarás crear.
- Cuando quieres evitar depender de clases concretas.
- Cuando necesitas que las subclases decidan qué producto instanciar.

## Estructura

- **Producto:** define la interfaz común de los objetos que se van a crear.
- **Producto concreto:** implementa esa interfaz.
- **Creador:** declara el método de fábrica que devuelve un producto.
- **Creador concreto:** redefine el método de fábrica para crear un producto específico.

## Ejercicios

- Tienes pequeños [enunciados](enunciados.md) para practicar este patrón.
- También tienes [diagramas](diagramas.md) para ver el flujo de cada ejercicio.

## Otras formas de implementar Factory Method

- **[Factory Method Clásico (*Subclases
  Creadoras*)](https://refactoring.guru/es/design-patterns/factory-method/java/example#example-0):** Define un método de
  creación abstracto en una clase base y delega en las subclases la decisión de qué producto concreto instanciar.
- **[Factory Method Parametrizado (*Parameterized
  Factory*)](https://www.digitalocean.com/community/tutorials/factory-design-pattern-in-java):** Recibe un parámetro
  (como un `String`, `Enum` o código de tipo) dentro del método fábrica para decidir mediante condicionales qué subclase
  concreta devolver.
- **[Simple Factory / Static Factory Method (*Fábrica
  Estática*)](https://refactoring.guru/es/design-patterns/factory-compared-with-other-creational-patterns):** Centraliza
  la lógica de creación en un único método estático (`Producto.crear(tipo)`) sin necesidad de crear una jerarquía de
  subclases creadoras (es un idiom previo al patrón completo).
- **[Factory con Registro Dinámico (*Factory Registry /
  Map*)](https://www.baeldung.com/java-replace-if-statements#2-using-a-factory-class):** Sustituye los bloques `if/else`
  o `switch` por un mapa o diccionario que asocia claves con funciones proveedoras (*Suppliers* o referencias a
  constructores), permitiendo registrar nuevos productos en tiempo de ejecución.

## Recursos

- [Refactoring.guru](https://refactoring.guru/es/design-patterns/factory-method/java/example#lang-features)