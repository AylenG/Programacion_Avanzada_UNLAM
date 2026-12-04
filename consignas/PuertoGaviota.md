# Puerto Gaviota: el metro

- **Estado:** ✅ Resuelto
- **Etiquetas:** GR: MST
- **Desafío grupal:** Sí
- **Vencimiento:** 08/10/2026
- **Solución:** [MTSPuertoGaviota.java](../src/progra/avanzada/ejercicios/unlam/MTSPuertoGaviota.java) y [resolución](#resolución)

## Descripción del problema

En el archipiélago de Puerto Gaviota, un puñado de islitas desperdigadas en el agua, la ciudad decidió por fin construir su metro. Entre isla e isla ya existen dos tipos de conexiones: los túneles, que van bajo tierra, y los puentes, que van por encima del agua.

El alcalde, Don Ceferino, tiene un pequeño problema: sufre de vértigo. Está firmemente convencido de que un metro que se precie de tal debe ir bajo tierra, y cada puente que aparezca en el proyecto le arruina una noche de sueño. Los túneles, en cambio, no lo desvelan en absoluto. Su única exigencia es que el metro use la menor cantidad posible de puentes.

Eso sí, el metro tiene que servir a los vecinos: desde cualquier isla debe poder llegarse a cualquier otra viajando en metro, aunque haya que hacer trasbordos en el camino. Por suerte, se sabe de antemano que entre los túneles y los puentes existentes alcanza para lograrlo. Y como la plata no sobra, tampoco se construirán tramos de más: solo los necesarios para que todas las islas queden comunicadas.

El objetivo es determinar cuántos puentes, como mínimo, habrá que incluir en el metro para que Don Ceferino pueda dormir lo más tranquilo posible.

## Modelo

El archipiélago se modela como un grafo no dirigido G = (V, E), donde:

- cada isla es un vértice,
- cada túnel y cada puente es una arista bidireccional que une dos islas.

Se garantiza que el grafo es conexo (es decir, con todos los túneles y puentes disponibles se puede ir de cualquier isla a cualquier otra).

## Datos de entrada

- Una línea con tres números:
  - la cantidad de islas N (1 ≤ N ≤ 10.000),
  - la cantidad de túneles K (0 ≤ K ≤ 12.000),
  - la cantidad de puentes M (0 ≤ M ≤ 12.000).
- Luego, K líneas, cada una con dos números: las dos islas que une el túnel correspondiente.
- Por último, M líneas, cada una con dos números: las dos islas que une el puente correspondiente.

## Datos de salida

Una única línea con un número entero: la cantidad mínima de puentes necesaria para construir el metro.

## Se pide

1. Explicar cómo puede modelarse este problema como uno de árbol abarcador de costo mínimo: qué peso conviene asignarle a cada tipo de conexión y qué representa el peso total del árbol resultante.
2. Escribir, en pseudocódigo, un algoritmo que resuelva el problema completo, es decir, que calcule la cantidad mínima de puentes.
3. Justificar la complejidad del algoritmo propuesto en función de N, K y M (equivalentemente, V = N y E = K + M), teniendo en cuenta los límites indicados en la sección de datos de entrada.

## Ejemplo

Entrada:

```
6 3 4
1 2
2 3
4 5
1 3
3 4
4 6
5 6
```

Hay 6 islas, 3 túneles (1–2, 2–3 y 4–5) y 4 puentes (1–3, 3–4, 4–6 y 5–6).

Salida esperada:

```
2
```

## Resolución

### 1. Modelado

Para este ejercicio lo mejor es asignarle pesos a los túneles y los puentes, de manera que el peso total resulte en la cantidad de puentes mínimos que se requieren para conectar todas las islas. Le asignamos un peso cero a los túneles y un peso uno a los puentes.

### 2. Pseudocódigo

```
ALGORITMO MST_Metro(grafo G)
    visitado ← arreglo de G.numVertices() booleanos en falso
    cola ← cola de prioridad vacía, ordenada por peso de menor a mayor
    cantVisitadas ← 1
    pesoTotal ← 0

    visitado[1] ← verdadero
    PARA CADA arista EN G.adyacentes(1) HACER
        cola.insertar(arista)
    FIN PARA

    MIENTRAS cantVisitadas < G.numVertices() Y NO cola.vacia() HACER
        minimo ← cola.extraerMinimo()

        SI NO visitado[minimo.hasta] ENTONCES
            visitado[minimo.hasta] ← verdadero
            cantVisitadas ← cantVisitadas + 1
            pesoTotal ← pesoTotal + minimo.peso

            PARA CADA arista EN G.adyacentes(minimo.hasta) HACER
                SI NO visitado[arista.hasta] ENTONCES
                    cola.insertar(arista)
                FIN SI
            FIN PARA
        FIN SI
    FIN MIENTRAS

    RETORNAR pesoTotal
FIN ALGORITMO
```

### 3. Complejidad

Con V = N y E = K + M:

- **Inicializar el arreglo de visitados:** O(N).
- **Consultar o marcar una isla:** O(1).
- **Cola de prioridad:** cada arista se inserta y se extrae a lo sumo una vez, y cada operación cuesta O(log E). En total, O((K+M)·log(K+M)).
- **Total:** O(N + (K+M)·log(K+M)).

Como el grafo es conexo (K + M ≥ N − 1) y, sin conexiones repetidas en exceso, log(K+M) es O(log N), la complejidad es **O((K+M) log N)**. Con los límites dados (N ≤ 10.000 y K + M ≤ 24.000) el grafo es poco denso.
