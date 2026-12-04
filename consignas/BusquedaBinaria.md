# Recurriendo a la Búsqueda Binaria

- **Estado:** ✅ Resuelto
- **Etiquetas:** CC: Relaciones de Recurrencia
- **Desafío grupal:** Sí
- **Vencimiento:** 10/09/2026
- **Solución:** teórica, en este mismo documento

## Consigna

Retomar el código de Búsqueda Binaria.

1. Plantear la relación de recurrencia.
2. Resolver por telescopía.
3. Expresar el resultado en notación O.
4. Resolver por árbol de llamadas.
5. Expresar el resultado en notación O.
6. Comparar ambos resultados.

Dada la necesidad de notación, se aceptará como entrega un enlace al archivo donde estuviera resuelto. El mismo debe tener acceso público.

## Resolución

### 1. Relación de recurrencia

```
T(n) = { K₀           si n ≤ 1
       { T(n/2) + K₁  si n > 1
```

### 2. Resolución por telescopía

```
T(n) = T(n/2) + K₁
     = T(n/4) + 2·K₁
     = T(n/2ⁱ) + i·K₁                [caso base: n/2ⁱ = 1 → i = log₂n]
     = T(1) + log₂n·K₁
     = K₀ + K₁·log₂n
```

### 3. Complejidad en notación O

`T(n) ∈ O(log n)`

### 4. Resolución por árbol de recursión

Cada llamada genera una sola llamada recursiva sobre la mitad del problema, así que el árbol es una cadena:

```
Nivel        Llamada     Costo
0            T(n)        K₁
1            T(n/2)      K₁
2            T(n/4)      K₁
...
log₂n        T(1)        K₀
```

Hay `log₂n + 1` niveles: los primeros `log₂n` cuestan `K₁` y el último `K₀`. Sumando:

`T(n) = K₁·log₂n + K₀`

### 5. Complejidad en notación O

`T(n) ∈ O(log n)`

### 6. Comparación

Los dos métodos llegan a la misma expresión, `K₀ + K₁·log₂n`, y por lo tanto a la misma cota O(log n).
