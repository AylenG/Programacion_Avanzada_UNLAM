# El Patio Maldito del Castillo de Rethmoor

- **Estado:** ✅ Resuelto
- **Etiquetas:** DA: división y conquista
- **Desafío grupal:** Sí
- **Vencimiento:** 17/09/2026
- **Solución:** [DivisionYConquista.java](../src/progra/avanzada/ejercicios/unlam/DivisionYConquista.java) y [resolución](#resolución)

## Historia

Cuenta la leyenda que, hace muchos siglos, el rey Aldric III ordenó pavimentar el patio de armas de su castillo con m × m losas cuadradas idénticas, donde m es siempre una potencia de 2, tal como dictaban los arquitectos reales de la época, fieles devotos de la geometría binaria.

Pero en la noche de la consagración una hechicera errante, despechada por no haber sido invitada al banquete, maldijo una única losa del patio. Nadie sabe con certeza cuál será la losa maldita hasta el día de la ceremonia: puede aparecer en cualquier rincón del patio, desde una esquina hasta el mismísimo centro.

La maldición es clara: ninguna pieza puede posarse sobre la losa maldita, así permanecerá descubierta para siempre, como recordatorio de la afrenta real.

Para cubrir el resto del patio, el rey convocó a sus canteros, quienes solo saben tallar un tipo de bloque: el tromino en L, una pieza formada por tres losas unitarias dispuestas en escuadra, como si a un bloque cuadrado de 2×2 le faltara un mordisco en una esquina.

El rey, impaciente y aficionado a la eficiencia, exige un método que funcione sin importar el tamaño del patio ni la posición de la losa maldita, y que sus arquitectos puedan aplicar una y otra vez, patio tras patio, castillo tras castillo.

## Enunciado formal

Un tromino es un conjunto de tres losas unitarias dispuestas en forma de L.

Se tiene un tablero de m × m losas unitarias, donde m es una potencia positiva de 2, con una losa prohibida (maldita) en una posición arbitraria del tablero.

Se pide una teselación (cubrimiento) del tablero que cumpla:

1. Toda losa, salvo la prohibida, queda cubierta por algún tromino.
2. Ningún tromino cubre la losa prohibida.
3. Dos trominós no se superponen entre sí.
4. Ningún tromino se extiende fuera del tablero.

### Ejemplo resuelto, 8×8

```
     c0  c1  c2  c3  c4  c5  c6  c7
f0    f   f   g   g   j   j   k   k
f1    f   b   b   g   j   c   c   k
f2    h   b   i   i   l   l   c   m
f3    h   h   i   a   a   l   m   m
f4    n   n   o   o   a   r   s   s
f5    n   d   X   o   r   r   e   s
f6    p   d   d   q   t   e   e   u
f7    p   p   q   q   t   t   u   u
```

`X` es la losa prohibida, y cada tromino está marcado por tres letras iguales.

## Se pide

- **a) Algoritmo.** Diseñar un algoritmo de divide y conquista que, dado el tamaño m del patio y la posición de la losa maldita, produzca una teselación válida. Puede expresarse en pseudocódigo, indicando claramente el caso base, el paso recursivo y cómo se determina qué losas quedan "prohibidas" en cada subtablero.
- **b) Correctitud.** Demostrar que el algoritmo produce siempre una teselación válida. Es decir, que satisface las cuatro condiciones del enunciado para cualquier tamaño de patio y cualquier posición inicial de la losa maldita.
- **c) Recurrencia y complejidad.** Plantear la recurrencia que describe el tiempo de ejecución del algoritmo en función de m, y resolverla (por expansión directa o mediante el teorema maestro) para obtener una cota asintótica cerrada. Justificar si dicha cota es óptima, considerando la cantidad de losas que deben cubrirse.
- **d) (Opcional) Cota de piezas.** Determinar cuántos trominós utiliza el algoritmo en total, en función de m, y verificar que dicho número coincide con lo esperado dado que se cubren m² − 1 losas.

## Resolución

### a) Algoritmo

Ver [DivisionYConquista.java](../src/progra/avanzada/ejercicios/unlam/DivisionYConquista.java).

### b) Correctitud

Demostración por inducción sobre k, con m = 2ᵏ y k ≥ 1.

**Propiedad:** para todo tablero de 2ᵏ × 2ᵏ con una losa prohibida en cualquier posición, el algoritmo produce una teselación que cumple las cuatro condiciones.

**Caso base (k = 1, tablero 2×2):** quedan tres losas sin la prohibida, y tres losas cualesquiera de un cuadrado 2×2 forman un tromino en L. El algoritmo les asigna a las tres un mismo identificador y saltea la prohibida.

**Hipótesis inductiva:** la propiedad vale para todo tablero de 2ᵏ × 2ᵏ.

**Paso inductivo (tablero de 2ᵏ⁺¹ × 2ᵏ⁺¹):** se divide en cuatro cuadrantes de 2ᵏ × 2ᵏ. La losa prohibida está en exactamente uno de ellos. En el centro del tablero se coloca un tromino que ocupa la losa central de cada uno de los otros tres cuadrantes. Así, cada cuadrante queda con exactamente una losa prohibida (la original o la ocupada por el tromino central), y por hipótesis inductiva el resto de cada cuadrante se tesela correctamente.

Se cumplen entonces las cuatro condiciones:

1. **Cobertura:** toda losa no prohibida queda cubierta por el tromino central o por la teselación de su cuadrante.
2. **Losa prohibida:** el tromino central no usa el cuadrante que la contiene, y la llamada sobre ese cuadrante la respeta.
3. **Sin superposición:** los cuadrantes son disjuntos, cada llamada trata como prohibida la losa ya ocupada por el tromino central, y cada tromino usa un identificador distinto.
4. **Dentro del tablero:** el tromino central está en el centro y cada llamada solo escribe dentro de su cuadrante.

#### Ejemplo de salida para m = 16 (`-1` es la losa maldita)

```
  4  4  5  5  9  9 10 10 25 25 26 26 30 30 31 31
  4  3  3  5  9  8  8 10 25 24 24 26 30 29 29 31
  6  3  7  7 11 11  8 12 27 24 28 28 32 32 29 33
  6  6  7  2  2 11 12 12 27 27 28 23 23 32 33 33
 14 14 15  2 19 19 20 20 35 35 36 36 23 40 41 41
 14 13 15 15 19 18 18 20 35 -1 34 36 40 40 39 41
 16 13 13 17 21 18 22 22 37 34 34 38 42 39 39 43
 16 16 17 17 21 21 22  1 37 37 38 38 42 42 43 43
 46 46 47 47 51 51 52  1  1 67 68 68 72 72 73 73
 46 45 45 47 51 50 52 52 67 67 66 68 72 71 71 73
 48 45 49 49 53 50 50 54 69 66 66 70 74 74 71 75
 48 48 49 44 53 53 54 54 69 69 70 70 65 74 75 75
 56 56 57 44 44 61 62 62 77 77 78 65 65 82 83 83
 56 55 57 57 61 61 60 62 77 76 78 78 82 82 81 83
 58 55 55 59 63 60 60 64 79 76 76 80 84 81 81 85
 58 58 59 59 63 63 64 64 79 79 80 80 84 84 85 85
```

### c) Recurrencia y complejidad

Relación de recurrencia:

```
T(m) = { k₀              si 1 < m ≤ 2
       { 4·T(m/2) + k₁   si m > 2
```

Resolución por Teorema Maestro:

- Parámetros: a = 4, b = 2, c = 0
- Exponente: log_b a = log₂ 4 = 2
- f(m) = k₁ ∈ O(m^(2 − ε)), por ejemplo con ε = 2 → Caso 1 (dominan las hojas)

Complejidad: `T(m) ∈ Θ(m^(log₂ 4))`, es decir, `T(m) ∈ Θ(m²)`.

**¿La cota es óptima?** El algoritmo tiene una complejidad de O(m²), según el Teorema Maestro. Esta complejidad es óptima porque, como mínimo, el algoritmo tiene que revisar y asignar un valor a cada una de las m² − 1 celdas no prohibidas de la matriz. Por lo tanto, cualquier solución necesita al menos m² operaciones. Como nuestro algoritmo tiene una complejidad de O(m²) y coincide con este límite inferior, su complejidad final es T(m) ∈ Θ(m²). Esto significa que no existe una solución que pueda resolver el problema en un orden menor de complejidad.

### d) Cota de piezas

Cada tromino ocupa 3 losas. Como el algoritmo cubre exactamente m² − 1 losas (todas menos la maldita), la cantidad de trominós usados es:

```
cant = (m² − 1) / 3
```

Se puede verificar en el punto de correctitud: para m = 16 obtenemos 85 trominós, y para m = 8 serían 21.
