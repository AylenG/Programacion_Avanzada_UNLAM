# Suma de Naturales

- **Estado:** ✅ Resuelto
- **Etiquetas:** DA: recursividad
- **Desafío grupal:** Sí
- **Vencimiento:** 03/09/2026
- **Solución:** [SumaDeNaturales.java](../src/progra/avanzada/ejercicios/unlam/SumaDeNaturales.java) (versión iterativa y recursiva)

## Consigna

Realizar la versión iterativa y recursiva de un programa que suma los primeros N números naturales.

Comparar ambas versiones en términos de complejidad computacional.

## Comparación

| Versión | Tiempo | Espacio adicional |
|---|---|---|
| Iterativa | O(n) | O(1) |
| Recursiva | O(n) | O(n), por la pila de llamadas |

Las dos hacen una cantidad de sumas proporcional a `n`, pero la recursiva además apila una llamada por cada número, por lo que puede lanzar `StackOverflowError` con un `n` grande.

Además, con `n <= 0` la versión recursiva nunca llega al caso base (`n == 1`), mientras que la iterativa devuelve 0.
