# ¿Qué es "Builder"?

## Concepto principal

Es un patrón de `diseño creacional` que permite construir objetos complejos paso a paso, separando el proceso de
construcción de su representación final.

Básicamente, permite producir distintos tipos y representaciones de un objeto empleando el mismo código de construcción.
Existen dos enfoques principales para aplicarlo según la necesidad del proyecto:

**1. Builder clásico (con Interfaz y Director):** Define una `interfaz` común con los pasos de construcción para que
distintos builders concretos creen representaciones completamente diferentes (por ejemplo, un coche físico y su manual
impreso) ejecutando la misma secuencia de pasos orquestada por un **Director**.

![Imagen representativa](../../../../resources/PAT-Builder2.jpg)

**2. Builder moderno (sin Interfaz ni Director / *Fluent Interface*):** Se implementa dentro de una única clase (o clase
interna estática) encadenando métodos (`setPaso1().setPaso2().build()`). Se utiliza cuando no necesitas múltiples
representaciones, sino evitar constructores telescópicos (con demasiados parámetros opcionales) y crear un único objeto
complejo de forma legible.

![Imagen representativa](../../../../resources/PAT-Builder1.jpg)

## ¿Cuándo usarlo?

- Cuando quieres evitar constructores "telescópicos" llenos de parámetros opcionales o valores `null`.
- Cuando necesitas que el código pueda crear diferentes representaciones de un mismo producto (ej. un objeto y su
  manual, o exportar datos a distintos formatos).
- Cuando la construcción de un objeto requiere varios pasos secuenciales que deben ejecutarse en un orden específico o
  reutilizarse.
- Cuando quieres aislar el código complejo de construcción de la lógica de negocio principal del producto.

## Estructura

- **Builder (Interfaz):** declara los pasos de construcción del producto que son comunes a todos los tipos de builders
  *(opcional en el enfoque moderno)*.
- **Builders Concretos:** ofrecen diferentes implementaciones de los pasos de construcción. Pueden producir objetos que
  no sigan una interfaz común.
- **Director:** define el orden en el que se llaman los pasos de construcción para crear y reutilizar configuraciones
  específicas de productos *(opcional en el enfoque moderno)*.
- **Producto:** el objeto complejo resultante. Los productos creados por distintos builders no tienen por qué pertenecer
  a la misma jerarquía de clases o interfaz.
- **Cliente:** asocia uno de los objetos builder con el director (o invoca directamente los pasos en el builder moderno)
  y obtiene el resultado final.

## Ejercicios

- Tienes pequeños [enunciados](enunciados.md) para practicar este patrón.
- También tienes [diagramas](diagramas.md) para ver el flujo de cada ejercicio.

## Otras formas de implementar Builder

- **[Builder Clásico con Director (*GoF Classic
  Builder*)](https://refactoring.guru/es/design-patterns/builder/java/example#example-0):** Separa la construcción en
  una interfaz `Builder`, varios builders concretos para distintas representaciones y un `Director` que orquesta el
  orden exacto de los pasos.
- **[Builder Moderno (*Fluent Interface / Static Inner
  Class*)](https://www.digitalocean.com/community/tutorials/builder-design-pattern-in-java):** Implementa el builder
  como una clase interna estática que encadena métodos (`this`) y finaliza con `.build()`, ideal para evitar
  constructores telescópicos y crear objetos inmutables.
- **[Step Builder (*Builder Encadenado por Pasos
  Obligatorios*)](https://www.baeldung.com/java-builder-pattern-step-by-step):** Utiliza múltiples interfaces
  intermedias donde cada método devuelve la interfaz del siguiente paso obligatorio, forzando en tiempo de compilación
  que el cliente siga un orden estricto y no olvide campos requeridos.
- **[Builder con Genéricos Recursivos (*Recursive Generics / Self-Bounded
  Builder*)](https://www.baeldung.com/java-builder-pattern-inheritance):** Permite heredar de un Builder sin perder el
  encadenamiento fluido de métodos gracias a genéricos recursivos (`Builder<T extends Builder<T>>`), evitando problemas
  de tipos al combinar clases padre e hija.

## Recursos

- [Builder Clasico by Refactoring.guru](https://refactoring.guru/es/design-patterns/builder)
- [Builder Moderno by digitalocean](https://www.digitalocean.com/community/tutorials/builder-design-pattern-in-java)