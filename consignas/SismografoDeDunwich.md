# El sismógrafo de Dunwich

- **Estado:** ⏳ Pendiente
- **Etiquetas:** TDA: heap
- **Desafío grupal:** Sí
- **Vencimiento:** 17/09/2026

## Contexto

Es 1928. El profesor Henry Armitage, bibliotecario de la Universidad de Miskatonic, te contrata como asistente de investigación tras los sucesos que sacudieron Dunwich el año pasado. En el pueblo nadie quiere hablar de lo que ocurrió en la granja de los Whateley, pero Armitage sabe que lo que fuera que irrumpió esa noche no desapareció del todo: quedó algo enterrado bajo la Colina del Centinela, y ese algo no está del todo dormido.

Con la ayuda de un colega del departamento de Física, Armitage instaló un sismógrafo modificado a pocos metros del lugar. El instrumento no mide terremotos, sino algo que el profesor insiste en llamar "resonancia dimensional": una magnitud que no figura en ningún manual, pero que el aparato registra con una lectura numérica nueva cada pocos minutos, de día y de noche, sin parar.

El problema es el siguiente. Una sola lectura fuera de rango no significa nada: el instrumento es viejo, la zona tiene napas subterráneas raras, y a veces alcanza con que un carro pase por el camino de tierra para que la aguja salte. Lo que le importa a Armitage es la tendencia central de todo el conjunto acumulado: si la mediana de las lecturas empieza a correrse hacia arriba de forma sostenida, es señal de que lo que está enterrado se está desperezando de verdad, y no del susto de un carro pasajero. Por eso quiere la mediana, y no el promedio: un solo dato desquiciado no te tiene que hacer sonar la alarma, pero un corrimiento sostenido del centro de los datos, sí.

El problema para vos es que las lecturas no paran de llegar, y Armitage te pide la mediana actualizada cada vez que entra al laboratorio. A veces cada cinco minutos, a veces golpeando la puerta en mitad de la noche. Y ya sospechás, con algo de espanto, que lo que está enterrado no piensa esperar a que termines de reordenar un array entero desde cero cada vez que llega un dato nuevo.

## El problema

Tenés un flujo de lecturas que van llegando una por una, sin ningún orden particular, sin que sepas de antemano cuántas van a llegar en total. Después de cada lectura nueva necesitás poder decirle a Armitage la mediana de todas las lecturas recibidas hasta ese momento (no la de las últimas N, sino la de todo el historial).

La restricción es de tiempo: no podés, cada vez que llega una lectura, reordenar toda la colección desde cero para encontrar el elemento del medio. Eso te costaría O(n log n) por cada lectura nueva, y con Armitage golpeando la puerta cada cinco minutos, no es posible. Necesitás una estructura que te permita insertar una lectura nueva y recalcular la mediana en O(log n), sin volver a mirar el historial completo cada vez.

## Un ejemplo pequeño

Antes de encarar el problema real, mirá qué pasa con apenas tres lecturas, en este orden: `7, 2, 9`.

1. Llega el 7. Es la única lectura que tenés hasta ahora. La mediana es, obviamente, 7.
2. Llega el 2. Ahora tenés {2, 7}. Con dos elementos, la mediana es el promedio de ambos: 4.5.
3. Llega el 9. Ahora tenés {2, 7, 9}. La mediana es el valor del medio una vez ordenados: 7.

Fijate que en ningún momento hizo falta mirar la lista completa para responder: en cada paso, lo único que importaba era saber qué hay justo en el centro de los datos vistos hasta ahí. Mantener ese centro actualizado sin rehacer todo el trabajo en cada lectura es, ni más ni menos, el problema que tenés que resolver.

## Tu tarea

Estas son las lecturas que van llegando al laboratorio, en este orden:

```
15, 3, 27, 9, 41, 12, 6, 33
```

1. **Pseudocódigo.** Diseñá el algoritmo completo, siguiendo la misma convención de sintaxis que ya utilizamos. Necesitás, como mínimo, una operación para insertar una lectura nueva y otra para consultar la mediana actual.
2. **Prueba.** Simulá tu propio pseudocódigo a mano con las ocho lecturas, en el orden dado. Después de cada una, mostrá el estado de tus estructuras y confirmá que la mediana que devuelve tu algoritmo es la que esperás.
3. **Esquema de uso.** Armitage no quiere la mediana por la mediana: la quiere para saber cuándo preocuparse. Con tu algoritmo devolviendo la mediana actualizada después de cada lectura, armá un esquema (en prosa, diagrama de flujo, o lo que te resulte más claro) de cómo usarías esa mediana para distinguir un salto aislado de un corrimiento sostenido. ¿Qué información adicional, más allá de la mediana del momento, necesitarías guardar para poder comparar "ahora" contra "hace un rato"?
4. **Complejidad.** Analizá la complejidad de cada operación de tu pseudocódigo (insertar una lectura y consultar la mediana) y compará contra la alternativa de reordenar todo el historial desde cero en cada lectura nueva. ¿Cómo se nota esa diferencia a medida que pasan los días y el historial crece?

## Pista

No necesitás una estructura que ordene todo el historial. Necesitás dos estructuras que se repartan las lecturas en dos mitades: una con los valores más chicos, otra con los más grandes. De esta manera, la frontera entre ambas siempre será la mediana.
