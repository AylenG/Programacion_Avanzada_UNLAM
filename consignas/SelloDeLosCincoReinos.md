# Crónicas de la Convergencia: El Sello de los Cinco Reinos

- **Estado:** ⏳ Pendiente
- **Etiquetas:** DA: branch and bound
- **Desafío grupal:** Sí
- **Vencimiento:** 05/11/2026

## Historia

El cielo sobre las Tierras Altas se había teñido de un bronce tormentoso. Tras milenios de calma, la Realidad misma comenzó a agrietarse y se abrieron de par en par cinco portales colosales de piedra antigua. Cada uno conectaba con una dimensión caótica del multiverso que amenazaba con devorar el mundo conocido si no era contenida a tiempo.

Para evitar el cataclismo, los cinco últimos Guardianes del Orden se reunieron en el santuario. Mantener cerrados los portales exigía un esfuerzo místico inmenso, y la energía de los guardianes era finita. Además, cada guardián tenía una afinidad distinta con la magia de cada portal: según a qué portal fuera enviado, su consumo diario de energía cambiaba notablemente.

El Alto Consejo del Orden debe tomar una decisión crucial antes del amanecer.

## Los guardianes

- **Alric**, el Caballero de la Luz.
- **Brann**, el Forjador de Fuego.
- **Celeste**, la Tejedora del Vacío.
- **Dorian**, el Paladín de la Tierra.
- **Elena**, la Guardabosques del Viento.

## Los portales

- **Volcano:** un mundo de fuego y magma.
- **Winter:** el páramo de hielo eterno.
- **Xenon:** la dimensión de la tormenta eléctrica.
- **Yggdrasil:** el bosque de raíces corrompidas.
- **Zenith:** el vacío celestial oscuro.

## El consumo de energía

Cristales de maná que consume por día cada guardián en cada portal:

| Guardián | Volcano | Winter | Xenon | Yggdrasil | Zenith |
|---|---|---|---|---|---|
| Alric | 9 | 4 | 7 | 8 | 5 |
| Brann | 6 | 8 | 3 | 7 | 9 |
| Celeste | 2 | 6 | 8 | 5 | 4 |
| Dorian | 5 | 3 | 9 | 4 | 7 |
| Elena | 7 | 6 | 4 | 2 | 8 |

## Tu misión

Usen branch-and-bound para encontrar la asignación que mantenga sellados los cinco portales con el menor consumo total de energía. Si el santuario se queda sin poder, el mundo será destruido.

- Cada guardián custodia exactamente un portal.
- Cada portal tiene exactamente un guardián.

## Reglas de exploración

Para que todos lleguemos al mismo árbol:

- Asignen los guardianes en orden: primero Alric, después Brann, Celeste, Dorian y Elena. Cada nivel del árbol decide el portal de un guardián.
- Usen Best-First: siempre se expande el nodo pendiente de menor cota. Si hay empate, el más profundo; si sigue el empate, el que se generó primero.
- Generen los hijos en orden de portal: V, W, X, Y, Z.
- Arranquen con `mejor = ∞` y poden todo nodo cuya cota sea mayor o igual que `mejor`.

## Entrega

- El árbol explorado, con la cota de cada nodo y el número de paso en que se expandió.
- Los nodos podados, indicando por qué.
- La asignación óptima y su consumo total.

Formatos sugeridos: un link compartido de Excalidraw, o un JPG/PDF compartido en Google Drive.

## Pista

Para dar el primer paso con éxito, calculen la cota inferior de la raíz: es la suma del valor más bajo de cada una de las cinco filas de la tabla. Después, abran las cinco primeras ramas, una por cada portal posible para el primer guardián.
