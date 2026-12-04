# Combinaciones de Dados

- **Estado:** ✅ Resuelto
- **Etiquetas:** DA: programación dinámica, dojobot
- **Desafío grupal:** No
- **Vencimiento:** 22/11/2026
- **Solución:** [Dados.java](../src/pa/dados/Dados.java)

## Consigna

Implementar una función que calcule de cuántas maneras distintas se puede obtener una suma objetivo lanzando una cantidad determinada de dados de seis caras (D6).

Un D6 es un dado estándar de seis caras numeradas del 1 al 6. Cada lanzamiento produce uno de estos seis valores con igual probabilidad.

## Ejemplos con 3 dados

| Llamada | Resultado |
|---|---|
| `calcularCombinaciones(3, 3)` | 1 (solo existe: 1+1+1) |
| `calcularCombinaciones(3, 7)` | 15 |
| `calcularCombinaciones(3, 10)` | 27 |
| `calcularCombinaciones(3, 12)` | 25 |
| `calcularCombinaciones(3, 18)` | 1 (solo existe: 6+6+6) |

## Notas

- Si la suma objetivo es imposible de alcanzar (menor a `cantidadDados` o mayor a `cantidadDados × 6`), la función debe retornar 0.
- Considerar que el orden de los dados importa: obtener [1,2,3] es diferente de obtener [3,2,1].

## Condiciones de entrega

- Usar exactamente la misma interfaz: no cambiar la documentación, los nombres de los métodos ni los tipos de retorno, ni quitar los `public`.
- Respetar el nombre de la clase (`Dados`) y del paquete (`pa.dados`).
- Resolver todo dentro de la misma clase, sin clases auxiliares.
- Se recomienda formatear el código (CTRL + SHIFT + F) en Eclipse antes de entregar.

La implementación interna es libre, así como todos los atributos y métodos privados que se consideren necesarios.
