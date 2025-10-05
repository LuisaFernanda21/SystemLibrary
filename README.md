# Proyecto: Sistema de Biblioteca Digital

Este proyecto en Java implementa un sistema sencillo de biblioteca digital a modo de ejercicio para la **Evidencia de Aprendizaje Unidad 3** del curso de Programación Orientada a Objetos.  El código sigue los lineamientos establecidos en el documento de la actividad y la rúbrica de evaluación, integrando conceptos de programación orientada a objetos, patrones de diseño, programación funcional y gestión de errores.

## Resumen de requisitos cumplidos

1. **Clases, subclases y relaciones**: se definen las clases principales `User`, `Customer`, `Book` y `Order`.  `Customer` hereda de `User` y la clase `Order` contiene una lista de `Book`, mostrando la relación de composición entre pedidos y libros.  Las instancias se manejan a través de una clase de servicio (`LibrarySystem`) que actúa como punto de acceso único a los datos.
2. **Patrones de diseño**: el proyecto implementa al menos dos patrones de diseño:
   - **Singleton**: la clase `LibrarySystem` utiliza el patrón Singleton para administrar las colecciones de usuarios, libros y pedidos.  Garantiza que exista una única instancia responsable de la lógica de negocio.
   - **Factory Method**: la clase `BookFactory` centraliza la creación de objetos `Book` de distintos géneros a partir de parámetros de entrada, desacoplando la creación concreta del resto de la aplicación.
   - **Strategy**: se emplea un patrón Strategy para calcular descuentos en los pedidos.  La interfaz `DiscountStrategy` se implementa en `NoDiscountStrategy` y `MemberDiscountStrategy`, permitiendo variar el comportamiento de cálculo de descuentos en tiempo de ejecución.
3. **Programación funcional**: se utilizan **Streams** y expresiones *lambda* para filtrar y transformar colecciones de objetos (`List<Book>`) y mostrar estadísticas.  Por ejemplo, el programa permite filtrar libros por género, buscar por título o calcular el precio total de un pedido utilizando operaciones como `filter`, `map` y `forEach`.
4. **Gestión de errores y validaciones**: todas las entradas del usuario se validan con bloques `try‑catch‑finally`.  Si se detecta un valor inválido (por ejemplo, un número fuera de rango o un dato no numérico), se muestra un mensaje de error claro y se vuelve a solicitar la entrada.  El programa nunca finaliza abruptamente ante un error de entrada, sino que guía al usuario para introducir valores válidos.

## Ejecución

El punto de entrada de la aplicación es la clase `LibraryApp` en el paquete `com.library`.  El sistema se ejecuta desde la línea de comandos utilizando el siguiente comando:

```bash
javac com/library/**/*.java
java com.library.LibraryApp
```

Una vez en ejecución, el programa despliega un menú con opciones para registrar libros, usuarios, crear pedidos, listar información o aplicar filtros utilizando streams.  Se pueden añadir más casos de uso fácilmente extendiendo las clases de dominio o implementando nuevas estrategias de descuento.

## Notas finales

- El código está documentado con comentarios que explican la intención de cada clase y método, siguiendo buenas prácticas de programación orientada a objetos.
- El diseño se mantuvo deliberadamente sencillo para enfocarse en cumplir los requisitos de la evidencia; sin embargo, se modularizó el código para facilitar su mantenimiento y ampliación.