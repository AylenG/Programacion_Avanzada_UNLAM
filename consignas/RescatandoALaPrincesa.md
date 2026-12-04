# Rescatando a la Princesa

- **Estado:** ✅ Resuelto
- **Etiquetas:** oia, grafos
- **Desafío grupal:** Sí
- **Vencimiento:** 08/10/2026
- **Solución:** [PrincipeDijkstra.java](../src/progra/avanzada/ejercicios/unlam/PrincipeDijkstra.java) y [resolución](#resolución)

Fuente: Certamen de Selección OIA 2008, Día 1, Problema 2. Olimpiada Informática Argentina. Contribución original de Laura Rivero y Guillermo García.

## Descripción del problema

Hace mucho tiempo existía un bosque con claros conectados por senderos. Un príncipe está en uno de esos claros y debe salvar a una princesa que está en otro claro. En algunos claros hay dragones que intentarán interceptar al príncipe en su camino hacia la princesa (cada dragón ataca solamente en un claro, nunca en un sendero).

El príncipe y los dragones se mueven todos a la misma velocidad. Los dragones pueden decidir quedarse quietos, esperando al príncipe en cualquier claro. Los senderos son bidireccionales y pueden tener distinto largo. Al comienzo no hay ningún dragón en el claro de la princesa ni en el del príncipe.

El objetivo es encontrar un camino desde el príncipe hasta la princesa que sea seguro: que garantice que el príncipe nunca se cruce con un dragón en ningún claro del recorrido. Entre todos los caminos seguros, interesa el más corto (o alguno de los más cortos, si hay más de uno).

## Modelo

El bosque se modela como un grafo no dirigido G = (V, E), donde:

- cada claro es un vértice,
- cada sendero es una arista bidireccional, con peso igual a su largo.

## Datos de entrada

- Una línea con tres números: la cantidad de claros c (2 ≤ c ≤ 100.000), la cantidad de senderos s (0 ≤ s ≤ 600.000) y la cantidad de dragones d (0 ≤ d ≤ 100).
- Una línea con dos números: el claro cf donde está la princesa y el claro cm donde está el príncipe (1 ≤ cm, cf ≤ c).
- Una línea con d números: los claros donde están los dragones.
- Luego, s líneas, cada una con tres números que describen un sendero: el claro inicial (1 ≤ cᵢ ≤ c), el claro final (1 ≤ c_f ≤ c) y el largo l del sendero (0 < l ≤ 1000).

## Datos de salida

Una única línea, con una de estas tres alternativas:

- `NO HAY CAMINO`, si no existe ningún camino que conecte el claro del príncipe con el de la princesa.
- `INTERCEPTADO`, si existe un camino entre ambos claros, pero ninguno de ellos es seguro.
- La lista de claros del camino seguro más corto, desde el claro del príncipe hasta el de la princesa, separados por espacios.

## Se pide

1. Explicar, en términos generales, qué condición determina si un dragón puede interceptar al príncipe en un claro dado. Pensarlo en función de tiempos de llegada (no alcanza con comparar solo distancias: hay que tener en cuenta que un dragón puede esperar).
2. Escribir, en pseudocódigo, un algoritmo que resuelva el problema completo: determinar si existe algún camino, si ese camino puede recorrerse de forma segura y, en ese caso, encontrar el más corto.
3. Justificar la complejidad del algoritmo propuesto en función de c y s (equivalentemente, V y E), teniendo en cuenta los límites indicados en la sección de datos de entrada.

## Ejemplo

Entrada:

```
9 10 2
9 1
8 5
1 2 3
1 3 2
2 3 4
2 6 1
3 8 1
8 6 5
4 5 2
3 4 2
3 6 2
6 9 3
```

Hay 9 claros, 10 senderos y 2 dragones; la princesa está en el claro 9, el príncipe en el claro 1, y los dragones están en los claros 8 y 5.

Salida esperada:

```
INTERCEPTADO
```

## Resolución

### 1. Condición de intercepción

Un dragón puede interceptar al príncipe en un claro dado si y solo si llega a ese claro en menor o al mismo tiempo que el príncipe. El tiempo de llegada se toma como proporcional a la distancia entre cada claro, ya que tanto el príncipe como los dragones van a la misma velocidad.

### 2. Pseudocódigo

```
Función resolverProblema():
    Si NO ExisteCaminoFisico():
        Retornar "NO HAY CAMINO"

    Td = calcularTiemposDragones()
    Retornar buscarCaminoSeguro(Td)


Función ExisteCaminoFisico():
    pila = nueva Pila()
    visitado = arreglo de booleanos(c+1) inicializado en Falso

    pila.apilar(claroPrincipe)
    visitado[claroPrincipe] = Verdadero

    Mientras pila NO esté vacía:
        actual = pila.desapilar()

        Si actual == claroPrincesa:
            Retornar Verdadero

        Para cada arista en Grafo[actual]:
            vecino = arista.destino
            Si NO visitado[vecino]:
                visitado[vecino] = Verdadero
                pila.apilar(vecino)

    Retornar Falso


Función calcularTiemposDragones():
    Td = arreglo de enteros(c+1) inicializado en INFINITO
    visitado = arreglo de booleanos(c+1) inicializado en Falso
    cola = nueva ColaDePrioridad()

    // Todos los dragones son origen a la vez
    Para cada dragon en listaDragones:
        Td[dragon] = 0
        cola.encolar(dragon, 0)

    Mientras cola NO esté vacía:
        minimo = cola.extraerMinimo()

        Si NO visitado[minimo]:
            visitado[minimo] = Verdadero

            Para cada arista en Grafo[minimo]:
                vecino = arista.destino
                largo = arista.largo

                Si NO visitado[vecino] Y Td[minimo] + largo < Td[vecino]:
                    Td[vecino] = Td[minimo] + largo
                    cola.encolar(vecino, Td[vecino])

    Retornar Td


Función buscarCaminoSeguro(Td):
    tiempoPrincipe = arreglo de enteros(c+1) inicializado en INFINITO
    predecesoresPrincipe = arreglo de enteros(c+1) inicializado en 0
    visitado = arreglo de booleanos(c+1) inicializado en Falso
    cola = nueva ColaDePrioridad()

    tiempoPrincipe[claroPrincipe] = 0
    cola.encolar(claroPrincipe, 0)

    Mientras cola NO esté vacía:
        minimo = cola.extraerMinimo()

        Si minimo == claroPrincesa:
            Romper ciclo

        Si NO visitado[minimo]:
            visitado[minimo] = Verdadero

            Para cada arista en Grafo[minimo]:
                vecino = arista.destino
                largo = arista.largo
                nuevoTiempo = tiempoPrincipe[minimo] + largo

                Si NO visitado[vecino] Y nuevoTiempo < tiempoPrincipe[vecino] Y nuevoTiempo < Td[vecino]:
                    tiempoPrincipe[vecino] = nuevoTiempo
                    predecesoresPrincipe[vecino] = minimo
                    cola.encolar(vecino, nuevoTiempo)

    Si tiempoPrincipe[claroPrincesa] == INFINITO:
        Retornar "INTERCEPTADO"

    pilaCamino = nueva Pila()
    actual = claroPrincesa

    Mientras actual != 0:
        pilaCamino.apilar(actual)
        actual = predecesoresPrincipe[actual]

    caminoFinal = ""
    Mientras pilaCamino NO esté vacía:
        caminoFinal = caminoFinal + pilaCamino.desapilar() + " "

    Retornar caminoFinal
```

### 3. Complejidad computacional

El tiempo de ejecución depende de las funciones principales del algoritmo. Primero, `ExisteCaminoFisico()` realiza un recorrido DFS que visita todos los claros y senderos una vez, por lo que tiene una complejidad de O(c + s).

Luego, `calcularTiemposDragones()` realiza un único Dijkstra con múltiples orígenes: todos los dragones entran a la cola con distancia 0, y así cada claro queda con el tiempo del dragón más cercano. La cantidad de dragones no multiplica el costo, por lo que su complejidad es O((c + s) log c).

Finalmente, `buscarCaminoSeguro()` realiza otro Dijkstra con algunas validaciones que toman tiempo constante, manteniendo la misma complejidad: O((c + s) log c).

Por lo tanto, se aplica la regla de la suma y la complejidad total está determinada por los algoritmos de Dijkstra, que es O((c + s) log c).
