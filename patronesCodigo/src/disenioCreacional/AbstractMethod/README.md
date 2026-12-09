# ¿Qué es "Abstract Factory"?

## Concepto principal

Es un patrón de `diseño creacional` que proporciona una `interfaz` para crear familias de objetos relacionados entre sí,
sin especificar sus clases concretas.

Básicamente, permite crear varios productos que pertenecen a una misma familia sin depender de sus implementaciones
concretas. Así, si necesitas cambiar la familia de productos, basta con utilizar otra fábrica concreta, sin modificar el
código que utiliza esos productos.

**Diferencia con Factory Method:** Factory Method se centra en crear un único producto mediante un método que las
subclases redefinen. En cambio, Abstract Factory permite crear varios productos relacionados entre sí mediante una misma
fábrica.

![Imagen representativa](../../../../resources/PAT-Abstract_Method.jpg)

## ¿Cuándo usarlo?

- Cuando necesitas crear familias de objetos relacionados entre sí.
- Cuando quieres evitar depender de clases concretas.
- Cuando necesitas garantizar que los productos creados sean compatibles entre sí.
- Cuando quieres cambiar una familia completa de productos sin modificar el código que los utiliza.

## Estructura

- **Fábrica abstracta:** define la interfaz con los métodos para crear cada tipo de producto de una familia.
- **Fábrica concreta:** implementa esos métodos y crea una familia específica de productos relacionados entre sí.
- **Producto abstracto:** define las interfaces de los distintos tipos de productos que forman parte de una misma
  familia y que están relacionados entre sí.
- **Producto concreto:** implementa las variantes específicas de cada producto, manteniendo la compatibilidad con los
  demás productos de su misma familia.

## Ejercicios

- Tienes pequeños [enunciados](enunciados.md) para practicar este patrón.
- También tienes [diagramas](diagramas.md) para ver el flujo de cada ejercicio.

## Otras formas de implementar Abstract Factory

- **[Abstract Factory Clásico (*Interfaces y Fábricas
  Concretas*)](https://refactoring.guru/es/design-patterns/abstract-factory/java/example#example-0):** Define una
  interfaz fábrica con múltiples métodos de creación (uno por cada producto de la familia) y una clase fábrica concreta
  por cada variante o tema completo.
- **[Abstract Factory con Prototype (*Fábricas basadas en
  Clonación*)](https://refactoring.guru/es/design-patterns/abstract-factory#relations-with-other-patterns):** En lugar
  de instanciar cada producto con `new` dentro de la fábrica concreta, la fábrica almacena prototipos preconfigurados de
  cada familia y los clona bajo demanda.
- **[Abstract Factory con Singleton (*Fábricas
  Únicas*)](https://www.digitalocean.com/community/tutorials/abstract-factory-design-pattern-in-java):** Combina ambos
  patrones haciendo que cada fábrica concreta sea un Singleton, ya que una aplicación normalmente solo necesita una
  instancia de la fábrica de cada familia de productos.
- **[Fábrica Dinámica por Reflexión o Inyección de Dependencias (*Reflection / DI
  Factory*)](https://www.baeldung.com/java-abstract-factory-pattern):** Resuelve y carga dinámicamente la familia de
  productos adecuada en tiempo de ejecución leyendo archivos de configuración o contenedores de dependencias, sin
  acoplar el código cliente a las fábricas concretas.

## Recursos

- [Refactoring.guru](https://refactoring.guru/es/design-patterns/abstract-factory/java/example#lang-features)