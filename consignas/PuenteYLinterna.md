# El puente y la linterna

- **Estado:** ⏳ Pendiente
- **Etiquetas:** DA: branch and bound
- **Desafío grupal:** Sí
- **Vencimiento:** 05/11/2026

## Problema

Cuatro personas tienen que cruzar un puente de noche y tienen una sola linterna. Sin linterna no se puede cruzar, en ningún sentido. Cruzan como máximo dos a la vez, y cuando cruzan dos van al ritmo de la más lenta.

| Persona | Tiempo de cruce |
|---|---|
| A | 1 min |
| B | 2 min |
| C | 5 min |
| D | 10 min |

**Objetivo:** que las cuatro lleguen a la otra orilla en el menor tiempo total.

**Acciones permitidas:** en cada ida cruzan exactamente dos personas; en cada vuelta regresa exactamente una.

## Parte 1: modelado

1. Definan una representación del estado. ¿El tiempo acumulado tiene que formar parte del estado? Justifiquen.
2. Diseñen una función de cota para este problema. Tiene que ser válida (justifiquen por qué) y usar algo más que el tiempo acumulado.

## Parte 2: Branch and Bound con Best-First

Ejecuten Branch and Bound con Best-First usando su cota, con estas reglas:

- Arrancan con `mejor = ∞`. Se poda todo nodo con cota ≥ mejor.
- De la cola sale el nodo de menor cota. Si hay empate, sale el de mayor tiempo acumulado; si sigue el empate, el que se generó primero.
- Los hijos se generan en este orden. Idas: AB, AC, AD, BC, BD, CD. Vueltas: A, B, C, D.
- Cuando el nodo que sale de la cola tiene cota ≥ mejor, el algoritmo termina.
- Identifiquen cada nodo por la secuencia de acciones desde la raíz (por ejemplo, `AB→ ←A`).

## Preguntas

1. ¿Por qué el algoritmo puede terminar apenas sale un nodo con cota ≥ mejor? ¿Pasaría lo mismo con un recorrido en profundidad?
2. ¿Por qué la primera solución completa que sale de la cola ya es la óptima?
3. Busquen en su árbol dos nodos que representen el mismo estado. ¿Se podría podar uno de ellos sin usar la cota? ¿Con qué criterio?
4. ¿Cuántos nodos tiene el árbol completo, sin ninguna poda?
5. En la solución óptima, ¿los dos más lentos cruzan juntos? Si dejan A, C y D fijos, ¿para qué valores de B conviene esa estrategia?

## Entrega

- Su representación del estado y su función de cota, con las justificaciones.
- Una tabla con el orden en que salen los nodos de la cola: paso, nodo, tiempo acumulado, cota y qué se hizo (expandir, podar o registrar solución).
- El árbol generado, con la solución óptima marcada con ★.
- Las respuestas a las preguntas.

Formato: enlace compartido de Excalidraw, o PDF/JPG compartido por Google Drive.
