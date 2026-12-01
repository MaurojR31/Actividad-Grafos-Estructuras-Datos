import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/** Dijkstra: encuentra el camino de menor costo desde un origen.
 * Requisito: todos los pesos deben ser no negativos.
 */
public final class Dijkstra {
    private Dijkstra() { }

    private static class Estado<T> {
        final T vertice;
        final long distancia;
        Estado(T vertice, long distancia) {
            this.vertice = vertice;
            this.distancia = distancia;
        }
    }

    public static class Resultado<T> {
        private final List<T> camino;
        private final long costo;
        Resultado(List<T> camino, long costo) {
            this.camino = camino;
            this.costo = costo;
        }
        public List<T> getCamino() { return Collections.unmodifiableList(camino); }
        public long getCosto() { return costo; }
        public boolean existeRuta() { return !camino.isEmpty(); }
    }

    public static <T> Resultado<T> caminoMinimo(Grafo<T> grafo, T origen, T destino) {
        Map<T, Long> distancia = new HashMap<>();
        Map<T, T> anterior = new HashMap<>();
        for (T v : grafo.vertices()) distancia.put(v, Long.MAX_VALUE);
        if (!distancia.containsKey(origen) || !distancia.containsKey(destino))
            throw new IllegalArgumentException("Origen o destino no existe en el grafo");

        PriorityQueue<Estado<T>> pendientes = new PriorityQueue<>(Comparator.comparingLong(e -> e.distancia));
        distancia.put(origen, 0L);
        pendientes.offer(new Estado<>(origen, 0L));

        while (!pendientes.isEmpty()) {
            Estado<T> estado = pendientes.poll();
            T actual = estado.vertice;
            if (estado.distancia != distancia.get(actual)) continue;
            if (actual.equals(destino)) break;

            for (Grafo.Arista<T> arista : grafo.vecinos(actual)) {
                if (arista.getPeso() < 0)
                    throw new IllegalArgumentException("Dijkstra no admite pesos negativos");
                long nuevaDistancia = estado.distancia + arista.getPeso();
                T vecino = arista.getDestino();
                if (nuevaDistancia < distancia.get(vecino)) {
                    distancia.put(vecino, nuevaDistancia);
                    anterior.put(vecino, actual);
                    pendientes.offer(new Estado<>(vecino, nuevaDistancia));
                }
            }
        }

        long costo = distancia.get(destino);
        if (costo == Long.MAX_VALUE) return new Resultado<>(List.of(), costo);
        List<T> camino = new ArrayList<>();
        for (T paso = destino; paso != null; paso = anterior.get(paso)) {
            camino.add(paso);
            if (paso.equals(origen)) break;
        }
        Collections.reverse(camino);
        return new Resultado<>(camino, costo);
    }
}
