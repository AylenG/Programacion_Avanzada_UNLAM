# La grilla del viernes a la noche

- **Estado:** ✅ Resuelto
- **Etiquetas:** GR: coloreo
- **Desafío grupal:** Sí
- **Vencimiento:** 22/10/2026
- **Solución:** teórica, en [este mismo documento](#resolución)

## Historia

Viernes, 22:40. En el Departamento de Ingeniería e Investigaciones Tecnológicas de la UNLaM queda una sola luz prendida: la de la oficina de Alfonsina, coordinadora de Ingeniería en Informática. El sistema que arma los horarios se cayó a media tarde (nadie sabe bien por qué, alguien menciona "una actualización") y el lunes a primera hora la grilla del cuatrimestre tiene que estar publicada.

Este cuatrimestre es especial. Por una excepción del rectorado, se habilitan a la vez las 12 materias de tercer año (tanto las que el plan ubica en el primer cuatrimestre como las del segundo) y no se consideran correlatividades. La idea es que un grupo de estudiantes pueda ponerse al día y cerrar tercer año, un paso necesario para el título intermedio de Técnico Universitario en Desarrollo de Software. Lo único que se pudo rescatar del sistema es una planilla con las preinscripciones de 18 de esos estudiantes.

Alfonsina todavía se acuerda del año pasado: un estudiante tuvo que elegir entre Sistemas Operativos y Seguridad de la Información porque se dictaban a la misma hora, y terminó postergando su título intermedio seis meses. "Este año no."

## Reglas del juego

- Cada materia tiene 4 horas semanales, así que ocupa una única franja horaria (por ejemplo, "martes de 18 a 22").
- Hay aulas y docentes de sobra: en una misma franja pueden dictarse todas las materias que haga falta. Lo único que limita es la superposición de estudiantes.
- Ningún estudiante puede tener dos de sus materias en la misma franja.
- Cada franja distinta que se habilita implica abrir el edificio un turno más (personal, limpieza, seguridad, luz). Alfonsina quiere habilitar la menor cantidad posible.

## Los datos

Materias a dictar, en el orden en que figuran en el plan de estudio (primero las del primer cuatrimestre y después las del segundo):

| Código | Materia |
|---|---|
| 3645 | Álgebra y Geometría Analítica II |
| 3646 | Paradigmas de Programación |
| 3647 | Requisitos Avanzados |
| 3648 | Diseño de Software |
| 3649 | Sistemas Operativos |
| 3650 | Seguridad de la Información |
| 3675 | Práctica Profesional Supervisada |
| 3651 | Probabilidad y Estadística |
| 3652 | Programación Avanzada |
| 3653 | Arquitecturas de Sistemas Software |
| 3654 | Virtualización de Hardware |
| 3655 | Auditoría y Legislación |

Materias a las que necesita inscribirse cada estudiante:

| Estudiante | Materias |
|---|---|
| Agustina | Seguridad de la Información, Virtualización de Hardware |
| Bruno | Práctica Profesional Supervisada, Probabilidad y Estadística |
| Camila | Álgebra y Geometría Analítica II, Virtualización de Hardware |
| Damián | Sistemas Operativos, Probabilidad y Estadística |
| Elena | Paradigmas de Programación, Probabilidad y Estadística |
| Facundo | Programación Avanzada, Virtualización de Hardware |
| Gisela | Probabilidad y Estadística, Auditoría y Legislación |
| Hernán | Paradigmas de Programación, Diseño de Software, Sistemas Operativos |
| Iara | Diseño de Software, Virtualización de Hardware |
| Joaquín | Paradigmas de Programación, Práctica Profesional Supervisada, Probabilidad y Estadística |
| Karina | Álgebra y Geometría Analítica II, Sistemas Operativos, Virtualización de Hardware |
| Lautaro | Paradigmas de Programación, Arquitecturas de Sistemas Software |
| Micaela | Sistemas Operativos, Seguridad de la Información |
| Nicolás | Requisitos Avanzados, Arquitecturas de Sistemas Software, Auditoría y Legislación |
| Oriana | Álgebra y Geometría Analítica II, Probabilidad y Estadística |
| Pablo | Paradigmas de Programación, Sistemas Operativos, Virtualización de Hardware |
| Rocío | Probabilidad y Estadística, Virtualización de Hardware |
| Sebastián | Sistemas Operativos, Programación Avanzada, Auditoría y Legislación |

Las materias y los códigos son los del plan de estudio 2023 de Ingeniería en Informática. Los estudiantes y la situación son ficticios.

## Consigna

Diseñen una asignación de franjas horarias para las 12 materias, utilizando la menor cantidad posible de franjas distintas, de manera que ningún estudiante tenga dos materias al mismo tiempo.

Expliquen su propuesta:

- cómo la construyeron;
- por qué es válida para los 18 estudiantes;
- por qué creen que no existe una asignación con menos franjas. Si no pueden demostrarlo, digan con qué evidencia cuentan y qué es lo que les falta para estar seguros.

Lunes, 8:05. Llegan dos inscripciones de último momento:

- Tomás necesita Álgebra y Geometría Analítica II, Sistemas Operativos y Probabilidad y Estadística.
- Vera necesita Álgebra y Geometría Analítica II y Paradigmas de Programación.

Para cada uno de los dos casos, respondan: ¿su asignación sigue siendo válida? ¿Hace falta habilitar una franja más? Justifiquen la respuesta: no alcanza con decir "lo volvimos a correr".

## Entrega

Se solicita una explicación de la resolución propuesta, con pseudocódigo e imágenes ilustrativas según fuera necesario.

## Resolución

### 1. Asignación de franjas horarias

Con 4 franjas alcanza para que ningún estudiante tenga dos materias al mismo tiempo, y 4 es el mínimo posible.

| Franja | Materias |
|---|---|
| 1 | Sistemas Operativos, Arquitecturas de Sistemas Software, Práctica Profesional Supervisada |
| 2 | Virtualización de Hardware, Auditoría y Legislación |
| 3 | Paradigmas de Programación, Álgebra y Geometría Analítica II, Programación Avanzada, Requisitos Avanzados, Seguridad de la Información |
| 4 | Probabilidad y Estadística, Diseño de Software |

### 2. Explicación de la propuesta

#### Cómo la construimos

Cada materia es un vértice y hay una arista entre dos materias si al menos un estudiante necesita cursar ambas, porque esas dos no pueden compartir franja. Así se obtienen 12 vértices y 25 aristas. Asignar franjas equivale a colorear el grafo de modo que vértices adyacentes tengan colores distintos (aplicamos el algoritmo de Welsh-Powell).

| Vértice | Código | Materia |
|---|---|---|
| A | 3645 | Álgebra y Geometría Analítica II |
| B | 3646 | Paradigmas de Programación |
| C | 3647 | Requisitos Avanzados |
| D | 3648 | Diseño de Software |
| E | 3649 | Sistemas Operativos |
| F | 3650 | Seguridad de la Información |
| G | 3675 | Práctica Profesional Supervisada |
| H | 3651 | Probabilidad y Estadística |
| I | 3652 | Programación Avanzada |
| J | 3653 | Arquitecturas de Sistemas Software |
| K | 3654 | Virtualización de Hardware |
| L | 3655 | Auditoría y Legislación |

#### Pseudocódigo (Welsh-Powell)

```
ALGORITMO AsignarFranjas(materias, estudiantes)
    G ← grafo con un vértice por materia y sin aristas
    PARA CADA estudiante EN estudiantes HACER
        PARA CADA par (u, v) de materias del estudiante HACER
            G.agregarArista(u, v)          // si ya existe, no se repite
        FIN PARA
    FIN PARA

    orden ← vértices de G ordenados por grado de mayor a menor
            (a igual grado, por letra)
    franja ← arreglo por vértice, sin asignar
    k ← 0

    MIENTRAS haya vértices sin franja HACER
        k ← k + 1
        PARA CADA v EN orden HACER
            SI v no tiene franja Y ningún adyacente de v tiene franja k ENTONCES
                franja[v] ← k
            FIN SI
        FIN PARA
    FIN MIENTRAS

    RETORNAR franja, k
FIN ALGORITMO
```

Orden obtenido (grado entre paréntesis): E(8), K(7), B(6), H(6), L(5), A(3), D(3), I(3), J(3), C(2), F(2), G(2).

![Grafo de materias coloreado; el número de cada vértice es su franja](img/grafo-grilla.png)

#### Por qué es válida para los 18 estudiantes

Si un estudiante necesita cursar dos materias, entre ellas hay una arista. El coloreo garantiza que los extremos de cada arista tienen franjas distintas. Por lo tanto, ningún estudiante tiene dos materias en la misma franja.

#### Por qué no existe una asignación con menos franjas

Sea χ(G) el número cromático del grafo, es decir, la menor cantidad de franjas posible.

- **Cota inferior, χ(G) ≥ 4:** Paradigmas, Diseño de Software, Sistemas Operativos y Virtualización de Hardware están todas conectadas entre sí (un K4 completo), porque cada par comparte al menos un estudiante. Necesitan 4 franjas distintas.
- **Cota superior, χ(G) ≤ 4:** el coloreo obtenido es válido y usa 4 franjas.

Por lo tanto, **χ(G) = 4**.

Welsh-Powell es una heurística y no garantiza el óptimo en general. Lo que demuestra que acá es óptimo es que su resultado coincide con la cota inferior.

### 3. Inscripciones del lunes (8:05)

#### Tomás (Álgebra, Sistemas Operativos, Probabilidad)

**¿Sigue siendo válida?** Sí. Sus pares de materias ya existían en el grafo: Álgebra-Sistemas Operativos, Álgebra-Probabilidad y Sistemas Operativos-Probabilidad. El grafo no cambia, así que la coloración sigue siendo la misma. Sus materias caen en las franjas 3, 1 y 4, todas distintas.

**¿Hace falta una franja más?** No.

#### Vera (Álgebra, Paradigmas)

**¿Sigue siendo válida?** No. Aporta una arista nueva: Álgebra-Paradigmas. Ningún estudiante cursaba ambas antes, y en la coloración actual ambas están en la franja 3, así que Vera tendría dos materias a la misma hora.

Con la arista nueva, Álgebra, Paradigmas, Sistemas Operativos, Probabilidad y Virtualización quedan todas conectadas entre sí (un K5 completo).

**¿Hace falta una franja más?** Sí. Son 5 materias que se superponen de a pares, así que con 4 franjas es imposible.

Con 5 alcanza: movemos Álgebra a la franja 5. Álgebra solo choca con Paradigmas, Sistemas Operativos, Probabilidad y Virtualización, que están en las franjas 3, 1, 4 y 2, así que la franja 5 queda libre de conflictos. El nuevo mínimo es 5.
