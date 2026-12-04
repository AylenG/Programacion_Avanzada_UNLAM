# Matrix: La Cacería del Agente Smith

- **Estado:** ✅ Resuelto
- **Etiquetas:** DA: división y conquista, dojobot
- **Desafío grupal:** No
- **Vencimiento:** 25/10/2026
- **Solución:** [Neo.java](../src/pa/matrix/Neo.java)

## Historia

En lo más profundo de la Matrix, los registros digitales esconden la presencia del Agente Smith, oculto entre millones de datos. El destino de la humanidad depende de Neo, el Elegido, quien debe rastrear su posición en un vasto entramado de números.

Los datos de la Matrix se representan como una matriz de enteros sin duplicados, con una estructura rígida y perfectamente ordenada:

- Cada fila crece de izquierda a derecha en orden ascendente.
- Cada columna crece de arriba hacia abajo en orden ascendente.

## Consigna

La misión es clara: localizar al Agente Smith en esta matriz de tamaño N×N.

Pero Neo no puede perder tiempo explorando casilla por casilla... El enfrentamiento requiere estrategia: implementar un algoritmo de división y conquista recursivo, capaz de reducir la complejidad y vencer la aparente inmensidad de la Matrix, logrando la búsqueda en un tiempo mejor que O(n²).

El éxito devolverá las coordenadas exactas donde Smith se oculta. El fracaso… significará perderse en el código infinito de la simulación.

## Ejemplo

Entrada:

```
 1  4  7 11
 2  5  8 12
 3  6  9 16
10 13 14 17
Objetivo: 5
```

Salida:

```
[1, 1]
```

## Condiciones de entrega

Se proporciona una plantilla para el ejercicio, con la interfaz externa y algunos detalles de implementación.

- Usar exactamente la misma interfaz: no cambiar la documentación, los nombres de los métodos ni los tipos de retorno, ni quitar los `public`.
- Respetar el nombre de la clase (`Neo`) y del paquete (`pa.matrix`).
- Resolver todo dentro de la misma clase, sin clases auxiliares.
- Se recomienda formatear el código (CTRL + SHIFT + F) en Eclipse antes de entregar.

La implementación interna es libre, así como todos los atributos y métodos privados que se consideren necesarios.
