# Mochila 0/1 con programación dinámica

- **Estado:** ⏳ Pendiente
- **Etiquetas:** DA: programación dinámica
- **Desafío grupal:** Sí
- **Vencimiento:** 19/11/2026

## Problema

Hay n objetos. El objeto i tiene un valor vᵢ y un peso wᵢ, los dos enteros positivos, y la mochila soporta un peso total W. Cada objeto se lleva entero o no se lleva. Hay que elegir el conjunto de objetos S de mayor valor que entre en la mochila:

```
max   Σ vᵢ        sujeto a   Σ wᵢ ≤ W
 S   i∈S                    i∈S
```

## 1. Diseño con la receta

Si en clase el diseño quedó incompleto, termínenlo. Pueden partir de la hoja de clase. Cada paso de la receta tiene que estar escrito y justificado:

| Paso | Qué hay que escribir |
|---|---|
| 1. Subproblema | Qué representa una celda de la tabla, en palabras. Qué dos índices hacen falta y por qué no alcanza con uno. |
| 2. Decisión / recurrencia | Qué opciones hay con el objeto i y la fórmula que elige la mejor. Tiene que incluir el caso en que el objeto no entra. |
| 3. Caso base | Cuánto vale la tabla cuando no hay objetos para elegir. |
| 4. Orden | En qué orden se llena la tabla, de modo que cada celda encuentre calculadas las celdas que necesita. |
| 5. Respuesta | Qué celda tiene el valor máximo y cómo se recorre la tabla hacia atrás para saber qué objetos se eligieron. |
| 6. Complejidad | Ver consigna 3. |

La recurrencia va como fórmula (en LaTeX, o escrita a mano en una foto legible) y el algoritmo, en pseudocódigo.

## 2. Implementación en Python

En el archivo `mochila.py`:

```python
def mochila(valores, pesos, capacidad):
    """Devuelve (valor_maximo, indices_elegidos)."""
```

- `indices_elegidos` es la lista de índices de los objetos elegidos, contando desde 0 y ordenada de menor a mayor.
- El código tiene que implementar el diseño del punto 1.
- No se pueden usar bibliotecas que resuelvan el problema.

Adjunten también un archivo `pruebas.py` que llame a `mochila` con los casos de la tabla siguiente y muestre, para cada uno, si el resultado coincide con el esperado.

### Casos de prueba

En todos estos casos la solución óptima es única.

| # | valores | pesos | capacidad | Valor máximo | Índices |
|---|---|---|---|---|---|
| 1 | `[200, 300, 150]` | `[3, 3, 1]` | 4 | 450 | `[1, 2]` |
| 2 | `[20, 30, 15, 25, 10]` | `[6, 13, 7, 10, 3]` | 20 | 55 | `[0, 3, 4]` |
| 3 | `[60, 100, 120]` | `[10, 20, 30]` | 50 | 220 | `[1, 2]` |
| 4 | `[10, 40, 30, 50]` | `[5, 4, 6, 3]` | 10 | 90 | `[1, 3]` |
| 5 | `[5, 4]` | `[1, 1]` | 0 | 0 | `[]` |
| 6 | `[]` | `[]` | 10 | 0 | `[]` |
| 7 | `[100]` | `[5]` | 4 | 0 | `[]` |

Los casos 1 y 2 son los de clase. El caso 3 es uno en el que falla elegir por la mejor relación valor/peso. Los casos 5 a 7 son bordes: capacidad 0, sin objetos y un objeto que no entra.

## 3. Complejidad

El análisis tiene que responder:

- Tiempo y espacio de su implementación, en función de n y W, justificados con la cantidad de celdas de la tabla y el trabajo que lleva cada una.
- ¿Por qué O(n·W) es pseudo-polinomial y no polinomial? Pista: comparen el tiempo con el tamaño de la entrada medido en bits.
- Para pensar: ¿se puede resolver usando una sola fila de la tabla? Si se hace, ¿qué se pierde?
