# Actividad: Grafos - Estructuras de Datos

Proyecto académico en Java que implementa tres modelos de grafos mediante listas de adyacencia:

1. Red social no dirigida y sin pesos.
2. Conexiones dirigidas entre ciudades y sin pesos.
3. Rutas de envío dirigidas y ponderadas (valores ilustrativos en miles de COP).

## Estructura

- `src/Grafo.java`: implementación genérica con listas de adyacencia.
- `src/Recorridos.java`: BFS (cola FIFO) y DFS (recursión/pila).
- `src/Dijkstra.java`: cálculo del camino de menor costo para pesos no negativos.
- `src/Main.java`: construye los tres casos y muestra sus recorridos.
- `RESULTADOS.txt`: salida esperada del programa.

## Requisitos

JDK 17 o superior.

## Compilar y ejecutar

```bash
javac -d out src/*.java
java -cp out Main
```

## Consideraciones

El orden BFS/DFS depende del orden de inserción de los vecinos. Se conserva dicho orden con `LinkedHashMap` y `ArrayList`.

Dijkstra no es un recorrido de visita equivalente a BFS/DFS; es un algoritmo de caminos mínimos y exige pesos no negativos. Se incluye para analizar el tercer caso, que es ponderado.

Referencia del curso: https://github.com/dfloaizab/Java_DataStructures/tree/4955eeacca114e0d35ce4704219b07265e4f4249/2026B/Unidad%203
