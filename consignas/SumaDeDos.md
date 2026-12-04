# Suma de Dos

- **Estado:** ✅ Resuelto
- **Etiquetas:** diagnóstico
- **Desafío grupal:** Sí
- **Vencimiento:** 27/08/2026
- **Solución:** [SumaDeDos.java](../src/progra/avanzada/ejercicios/unlam/SumaDeDos.java) (fuerza bruta, O(n²))

## Consigna

Dado un arreglo de enteros `nums` y un entero `target`, devolvé los índices de los dos números tales que su suma sea igual a `target`.

Podés asumir que cada entrada tiene exactamente una única solución y que no podés usar el mismo elemento dos veces.

Podés devolver la respuesta en cualquier orden.

## Ejemplos

### Ejemplo 1

```
Entrada: nums = [2,7,11,15], target = 9
Salida:  [0,1]
```

Como `nums[0] + nums[1] == 9`, devolvemos `[0, 1]`.

### Ejemplo 2

```
Entrada: nums = [3,2,4], target = 6
Salida:  [1,2]
```

### Ejemplo 3

```
Entrada: nums = [3,3], target = 6
Salida:  [0,1]
```

## Restricciones

- `2 <= nums.length <= 10⁴`
- `-10⁹ <= nums[i] <= 10⁹`
- `-10⁹ <= target <= 10⁹`
- Existe una única respuesta válida.

## Desafío adicional

¿Podés idear un algoritmo con complejidad temporal menor a O(n²)?
