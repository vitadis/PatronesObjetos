# ¿Qué es "Factory Method"?

## Concepto principal
Es un patrón de `diseño creacional` que proporciona una `interfaz` para crear objetos en una `superclase`, mientras permite a las subclases decidir qué tipo de objeto se creará.

Básicamente, permite separar la creación de un objeto de su utilización. Así, si cambia el tipo de producto que necesitas crear, no tienes que modificar el código que utiliza ese producto.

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

## Recursos
- [Refactoring.guru](https://refactoring.guru/es/design-patterns/factory-method/java/example#lang-features)