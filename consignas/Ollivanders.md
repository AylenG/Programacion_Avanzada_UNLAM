# Ollivanders: la varita elige al mago

- **Estado:** ⏳ Pendiente
- **Etiquetas:** DA: greedy
- **Desafío grupal:** Sí
- **Vencimiento:** 24/09/2026
- **Código base:** [Greedy.java](../src/progra/avanzada/ejercicios/unlam/Greedy.java) (falta implementar `asignar`)

## Historia

Cada año, la semana antes de que empiece el curso en Hogwarts, la tienda de Ollivander se llena de brujas y magos de primer año esperando encontrar su varita. La tradición dice que es la varita la que elige al mago, y que el proceso es impredecible: se prueban varitas una por una hasta que alguna "siente" bien.

Pero este año Ollivander quiere probar algo distinto. Antes de abrir la tienda midió (con instrumentos que sólo él entiende, entre núcleo, madera y temperamento) qué tan bien encaja cada mago que va a venir ese día con cada varita disponible. A menor número, mejor el ajuste. Ahora quiere saber, antes de que entre el primer cliente, cuál es la forma de repartir las varitas entre los magos que minimiza el desajuste total de la tienda... y te pidió ayuda a vos, que justo venís estudiando algoritmos, para resolverlo antes de la hora de apertura.

## Enunciado formal

Hay n magos y n varitas: exactamente una varita para cada mago. Para cada mago i y cada varita j existe un costo C_ij ≥ 0 que mide el desajuste entre ese mago y esa varita (a menor C_ij, mejor el ajuste).

Una asignación es una función biyectiva σ que le hace corresponder a cada mago i una varita distinta σ(i) (ningún mago se queda sin varita, y ninguna varita se reparte entre dos magos). El costo total de una asignación σ es:

```
costo(σ) = Σ (i = 1..n) C_i,σ(i)
```

El objetivo es encontrar la asignación σ que minimiza `costo(σ)`.

## Ejemplo

Ollivander mide el desajuste entre 4 magos y las 4 varitas que tiene disponibles ese día:

| Mago \ Varita | Acebo y pluma de fénix, 11" | Vid y fibra de corazón de dragón, 10¾" | Sauce y pelo de unicornio, 14" | Espino y pelo de unicornio, 10" |
|---|---|---|---|---|
| Harry Potter | 2 | 7 | 5 | 6 |
| Hermione Granger | 6 | 3 | 4 | 8 |
| Ron Weasley | 5 | 6 | 2 | 4 |
| Draco Malfoy | 7 | 5 | 6 | 3 |

Por ejemplo, la asignación que le da a cada mago la varita de su misma columna (Harry-Acebo, Hermione-Vid, Ron-Sauce, Draco-Espino) tiene costo 2 + 3 + 2 + 3 = 10.

¿Es esa la mejor asignación posible, entre las 4! = 24 formas de repartir las varitas? Esa es la pregunta que tu algoritmo tiene que responder.

## Se pide

- **a)** Diseñá, usando un enfoque ávido, un algoritmo que reciba la matriz de costos C y devuelva una asignación de magos a varitas.
- **b)** Analizá la complejidad temporal de tu algoritmo y expresala en notación O.
- **c)** ¿Tu algoritmo garantiza encontrar siempre la asignación de costo mínimo? Justificá con un ejemplo o una demostración, según corresponda.

## Pista

Pensá qué puede pasar si dos magos podrían usar razonablemente bien la misma varita, pero para uno de los dos esa es casi su única opción decente.
