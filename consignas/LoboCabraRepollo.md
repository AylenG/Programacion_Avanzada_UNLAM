# El Lobo, la Cabra y el Repollo

- **Estado:** ⏳ Pendiente
- **Etiquetas:** DA: backtracking
- **Desafío grupal:** Sí
- **Vencimiento:** 29/10/2026

## Problema

Un granjero debe cruzar un río llevando consigo un lobo, una cabra y un repollo. Dispone de una balsa que, además de él, puede transportar un solo pasajero a la vez (o ninguno). La balsa solo se mueve si el granjero va en ella.

**Restricciones de convivencia.** Si el granjero no está en la misma orilla:

| Quedan juntos sin el granjero | Qué pasa |
|---|---|
| Lobo y cabra | El lobo se come a la cabra |
| Cabra y repollo | La cabra se come el repollo |

Ambas situaciones deben evitarse en todo momento.

**Objetivo:** encontrar una secuencia de viajes que lleve a los cuatro desde la orilla izquierda (origen) hasta la orilla derecha (destino) sin que ocurra ningún accidente.

## Representación del estado

Cada estado es un hash (diccionario) con una clave por participante. El valor indica en qué orilla está: 0 = izquierda, 1 = derecha.

```
Estado          = {g: granjero, l: lobo, c: cabra, r: repollo}
Estado inicial  = {g: 0, l: 0, c: 0, r: 0}   // todos en la orilla izquierda
Estado objetivo = {g: 1, l: 1, c: 1, r: 1}   // todos en la orilla derecha
```

La balsa no necesita una clave propia: siempre está en la orilla del granjero.

## Acciones

En cada paso el granjero cruza a la otra orilla de una de estas cuatro formas:

- llevando el lobo,
- llevando la cabra,
- llevando el repollo,
- solo (sin pasajero).

Una acción con pasajero solo es posible si ese pasajero está en la misma orilla que el granjero. Por ejemplo, desde `{g: 1, l: 0, c: 1, r: 0}` no se puede "llevar el lobo": el lobo está en la otra orilla. Las acciones imposibles no se dibujan en el árbol.

Cruzar cambia el valor de `g` (de 0 a 1 o de 1 a 0) y, si lleva pasajero, también el de su clave. Ejemplo: desde `{g: 0, l: 0, c: 0, r: 0}`, llevar la cabra da `{g: 1, l: 0, c: 1, r: 0}`.

## Poda

El algoritmo descarta un estado nuevo, sin expandirlo, en dos casos:

- **Estado inválido:** viola alguna restricción de convivencia.
- **Estado repetido:** ya aparece en el camino actual, desde la raíz hasta el nodo que se está expandiendo. Volver a él solo haría dar vueltas en círculo.

## Estrategia: backtracking

El algoritmo explora en profundidad. Desde cada estado prueba las acciones posibles en orden. Si un estado nuevo es válido y no es repetido, lo agrega al camino y sigue desde ahí. Si ninguna acción sirve (callejón sin salida), lo quita del camino y vuelve al estado anterior para probar la acción siguiente. Se detiene al llegar por primera vez al estado objetivo.

## Consigna

### 1. Las cinco operaciones

Antes de dibujar, completen la tabla con lo que significa cada operación del esquema general de backtracking en este problema:

| Operación | ¿Qué significa en este problema? |
|---|---|
| Solución | |
| Extender | |
| Factible | |
| Registrar | |
| Borrar | |

### 2. Árbol de espacio de estados

Ejecuten el algoritmo en papel partiendo de `{g: 0, l: 0, c: 0, r: 0}` y dibujen el árbol de estados explorados hasta encontrar la primera solución, en el orden en que el algoritmo los visita.

**Orden de las acciones:** lleva lobo → lleva cabra → lleva repollo → solo.

Para cada nodo indiquen:

- el estado, en formato `{g, l, c, r}`;
- la acción que llevó a él, como etiqueta del arco;
- su situación, con esta notación:

| Marca | Significado |
|---|---|
| ✗ | Inválido: anoten qué restricción viola |
| ↺ | Repetido: ya está en el camino actual |
| ⤺ | Callejón sin salida: ninguna acción sirvió y el algoritmo retrocede |
| ★ | Forma parte de la solución encontrada |

### 3. Preguntas de análisis

1. ¿Cuántos estados distintos tiene el espacio de búsqueda? ¿Cuántos son válidos? ¿Son todos alcanzables desde el estado inicial?
2. ¿Cuántas soluciones mínimas (en cantidad de viajes) existen? Escríbanlas. ¿Qué relación hay entre ellas, y por qué?
3. Repitan el recorrido con el orden lleva repollo → lleva cabra → lleva lobo → solo. ¿Qué solución encuentran? ¿Cambia la cantidad de nodos explorados? ¿Qué conclusión sacan sobre el orden de las acciones?
4. ¿Qué pasaría si el algoritmo no descartara los estados repetidos? Muestren un ejemplo concreto en su árbol.
5. ¿Garantiza backtracking que la primera solución encontrada sea la de menos viajes? ¿Pasa en este problema? ¿Por qué?

## Entrega

- El árbol del punto 2, completo y con la notación pedida.
- La tabla del punto 1 y las respuestas del punto 3.
