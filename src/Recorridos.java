import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/** Recorridos BFS y DFS para grafos representados con lista de adyacencia. */
public final class Recorridos {
    private Recorridos() { }

    /** BFS: visita por niveles y usa una cola FIFO. */
    public static <T> List<T> bfs(Grafo<T> grafo, T inicio) {
        List<T> orden = new ArrayList<>();
        Set<T> visitados = new HashSet<>();
        Queue<T> cola = new ArrayDeque<>();
        visitados.add(inicio);
        cola.offer(inicio);
        while (!cola.isEmpty()) {
            T actual = cola.poll();
            orden.add(actual);
            for (Grafo.Arista<T> arista : grafo.vecinos(actual)) {
                T vecino = arista.getDestino();
                if (visitados.add(vecino)) cola.offer(vecino);
            }
        }
        return orden;
    }

    /** DFS: explora una rama hasta donde puede y luego retrocede (recursion/pila). */
    public static <T> List<T> dfs(Grafo<T> grafo, T inicio) {
        List<T> orden = new ArrayList<>();
        Set<T> visitados = new HashSet<>();
        dfsAuxiliar(grafo, inicio, visitados, orden);
        return orden;
    }

    private static <T> void dfsAuxiliar(Grafo<T> grafo, T actual,
                                         Set<T> visitados, List<T> orden) {
        visitados.add(actual);
        orden.add(actual);
        for (Grafo.Arista<T> arista : grafo.vecinos(actual)) {
            T vecino = arista.getDestino();
            if (!visitados.contains(vecino))
                dfsAuxiliar(grafo, vecino, visitados, orden);
        }
    }
}
