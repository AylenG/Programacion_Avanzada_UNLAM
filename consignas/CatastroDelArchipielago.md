# El Catastro del Archipiélago

- **Estado:** ✅ Resuelto
- **Etiquetas:** grafos
- **Desafío grupal:** Sí
- **Vencimiento:** 01/10/2026
- **Solución:** [Grafo.java](../src/progra/avanzada/ejercicios/unlam/Grafo.java) (DFS iterativo) y [resolución](#resolución)

## Historia

Arrancó la temporada del "Reto de las Islas" en el server de Minecraft: la comunidad generó un mundo nuevo especialmente para la ocasión, y un aldeano cartógrafo exportó el mapa de todo el bioma oceánico como si fuera un chunk gigante. Cada jugador va a spawnear en una isla distinta de ese archipiélago, y el tamaño de la isla que le toque define con cuántos cofres de loot arranca (corre el rumor de que en alguna de las grandes hay hasta un monumento oceánico entero, guardianes incluidos; las de una sola baldosa, en cambio, no tienen ni para un cartel de bienvenida). Antes de largar la temporada, el equipo de mapas necesita el catastro completo: no alcanza con saber cuántas islas hay, hace falta el tamaño exacto de cada una, ordenadas de la más grande a la más chica, para armar la tabla de asignación de forma justa.

## Enunciado

Se recibe el export del chunk oceánico como una matriz binaria de `m` x `n`, donde `'1'` representa tierra y `'0'` representa agua. Una isla se forma conectando celdas de tierra adyacentes horizontal o verticalmente (no en diagonal), y se puede asumir que los cuatro bordes de la matriz están completamente rodeados de agua.

A diferencia del catastro básico (que solo cuenta islas), se pide devolver un único array con el tamaño de cada isla (la cantidad de baldosas de tierra que la componen), ordenado de mayor a menor.

### Ejemplo 1

```
Entrada
grid = [
    ["1","1","1","1","0"],
    ["1","1","0","1","0"],
    ["1","1","0","0","0"],
    ["0","0","0","0","0"]
]
Salida
[9]
```

Todo el terreno está conectado en una sola isla de 9 baldosas.

### Ejemplo 2

```
Entrada
grid = [
    ["1","1","0","0","0"],
    ["1","1","0","0","0"],
    ["0","0","1","0","0"],
    ["0","0","0","1","1"]
]
Salida
[4,2,1]
```

Tres islas: el bloque de arriba a la izquierda (4 baldosas), el par de abajo a la derecha (2 baldosas) y la baldosa suelta del medio (1 baldosa), devueltas de mayor a menor, no en el orden en que aparecen en el mapa.

## Restricciones

```
m == grid.length
n == grid[i].length
1 <= m, n <= 300
grid[i][j] es '0' o '1'.
```

## Se pide

1. Resolver el pseudocódigo con algún algoritmo de grafos, justificando brevemente la elección.
2. Devolver el array de tamaños ya ordenado.
3. Indicar la complejidad de la solución completa en función de `m` y `n`.

## Resolución

### 1. Pseudocódigo

Se resolvió mediante DFS iterativo, ya que se recorre toda la matriz y, cuando se encuentra una isla, comienza el algoritmo para recorrer sus "nodos", que son los 1 de la matriz.

```
función resolver(res, grid[m][n])
    pila     ← pila vacía
    visitado ← matriz m×n en falso
    tamanio  ← 0

    para i de 0 a m-1:
        para j de 0 a n-1:

            si visitado[i][j]: continuar

            si grid[i][j] = '1' y no visitado[i][j]:
                apilar(pila, (i,j))
                visitado[i][j] ← verdadero

            mientras pila no vacía:
                (f,c) ← desapilar(pila)
                tamanio ← tamanio + 1

                si f-1 ≥ 0 y grid[f-1][c] = '1' y no visitado[f-1][c]:    // arriba
                    apilar(pila, (f-1,c));  visitado[f-1][c] ← verdadero
                si f+1 < m y grid[f+1][c] = '1' y no visitado[f+1][c]:    // abajo
                    apilar(pila, (f+1,c));  visitado[f+1][c] ← verdadero
                si c-1 ≥ 0 y grid[f][c-1] = '1' y no visitado[f][c-1]:    // izquierda
                    apilar(pila, (f,c-1));  visitado[f][c-1] ← verdadero
                si c+1 < n y grid[f][c+1] = '1' y no visitado[f][c+1]:    // derecha
                    apilar(pila, (f,c+1));  visitado[f][c+1] ← verdadero

            si tamanio > 0:
                agregar(res, tamanio)
                tamanio ← 0

    ordenar res de mayor a menor
```

### 2. Array ordenado

El array se ordena al finalizar el recorrido.

### 3. Complejidad computacional

`O(m·n·log(m·n))`

- **Recorrido:** O(m·n), porque cada celda se apila a lo sumo una vez y revisa sus 4 vecinos.
- **Ordenamiento:** O(k·log k), con k la cantidad de islas.
- **Total:** O(m·n + k·log k). En el peor caso (patrón de tablero de ajedrez) k ≈ m·n/2, y queda O(m·n·log(m·n)).
- **Espacio:** O(m·n), por la matriz `visitado`, la pila y el resultado.
