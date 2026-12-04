# Cambio con la Cantidad Mínima de Monedas

- **Estado:** ⏳ Pendiente
- **Etiquetas:** DA: programación dinámica
- **Desafío grupal:** Sí
- **Vencimiento:** 12/11/2026

## Problema

Se tienen monedas de valores D = {d₁, …, dₖ}, enteros positivos y distintos, con cantidad ilimitada de cada una. Se quiere pagar exactamente un monto M ≥ 0 usando la mínima cantidad de monedas. Si no se puede pagar M, hay que indicarlo.

**Ejemplo:** con D = {1, 3, 4} y M = 6, la respuesta es 2 monedas (3 + 3).

## Parte 1: análisis

### La estrategia ávida

Calcular cuánto da "usar siempre la moneda más grande que entre" para D = {1, 3, 4} y M = 6. ¿Es óptima?

### Diseño con la receta

Responder cada paso:

| Paso | Pregunta |
|---|---|
| 1. Subproblema | ¿Qué calcula m(…)? ¿Qué parámetros necesita? Definir en palabras. |
| 2. Decisión | ¿Qué opciones hay en el último paso? Escribir la recurrencia. |
| 3. Caso base | ¿Qué subproblemas se responden sin recursión? ¿Qué vale un monto imposible? |
| 4. Orden | ¿De qué valores depende cada m(…)? ¿En qué orden se llena la tabla? |
| 5. Respuesta | ¿Qué valor resuelve el problema original? |
| 6. Complejidad | Tiempo y espacio, en función de M y k: (cantidad de subproblemas) × (costo de decidir). |

### La tabla a mano

Completar para D = {1, 3, 4}:

| x | 0 | 1 | 2 | 3 | 4 | 5 | 6 |
|---|---|---|---|---|---|---|---|
| m(x) | | | | | | | |

### Un caso imposible

¿Qué devuelve este diseño para D = {4, 5} y M = 7? ¿En qué paso de la receta se resuelve?

## Parte 2: implementación en Python

Implementar dos funciones con el mismo diseño. Cada una devuelve la mínima cantidad de monedas como `int`, o `None` si M no se puede pagar:

- `min_monedas_memo(D, M)`: top-down, recursiva, con un diccionario de memoización compartido por todas las llamadas.
- `min_monedas_tabla(D, M)`: bottom-up, sin recursión, llenando una lista.

### Casos de prueba

El archivo tiene que pasarlos sin errores, con las dos funciones:

```python
for f in (min_monedas_memo, min_monedas_tabla):
    assert f([1, 3, 4], 6) == 2
    assert f([1, 3, 4], 7) == 2
    assert f([1, 5, 10, 25], 63) == 6
    assert f([4, 5], 13) == 3
    assert f([4, 5], 7) is None
    assert f([2], 0) == 0
```

## Bonus (+1)

Implementen `monedas_usadas(D, M)`: devuelve una lista con las monedas de una solución óptima, o `None` si no hay. Por ejemplo, `monedas_usadas([4, 5], 13)` puede devolver `[4, 4, 5]` en cualquier orden.
