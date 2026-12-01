import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Grafo implementado mediante lista de adyacencia.
 * Si dirigido=false, cada arista se agrega en ambos sentidos.
 * Si dirigido=true, la arista conserva la direccion origen -> destino.
 * El peso por defecto es 1; para grafos ponderados se especifica explicitamente.
 */
public class Grafo<T> {
    public static class Arista<T> {
        private final T destino;
        private final int peso;

        public Arista(T destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
        public T getDestino() { return destino; }
        public int getPeso() { return peso; }
        @Override public String toString() { return destino + (peso == 1 ? "" : "(" + peso + ")"); }
    }

    private final boolean dirigido;
    private final Map<T, List<Arista<T>>> adyacencia = new LinkedHashMap<>();

    public Grafo(boolean dirigido) { this.dirigido = dirigido; }

    public void agregarVertice(T vertice) {
        if (vertice == null) throw new IllegalArgumentException("El vertice no puede ser null");
        adyacencia.putIfAbsent(vertice, new ArrayList<>());
    }

    public void agregarArista(T origen, T destino) { agregarArista(origen, destino, 1); }

    public void agregarArista(T origen, T destino, int peso) {
        validarVertice(origen);
        validarVertice(destino);
        adyacencia.get(origen).add(new Arista<>(destino, peso));
        if (!dirigido) adyacencia.get(destino).add(new Arista<>(origen, peso));
    }

    private void validarVertice(T vertice) {
        if (!adyacencia.containsKey(vertice))
            throw new IllegalArgumentException("Vertice inexistente: " + vertice);
    }

    public boolean esDirigido() { return dirigido; }
    public int cantidadVertices() { return adyacencia.size(); }
    public List<T> vertices() { return Collections.unmodifiableList(new ArrayList<>(adyacencia.keySet())); }
    public List<Arista<T>> vecinos(T vertice) {
        validarVertice(vertice);
        return Collections.unmodifiableList(adyacencia.get(vertice));
    }

    public void imprimirListaAdyacencia() {
        for (Map.Entry<T, List<Arista<T>>> entrada : adyacencia.entrySet()) {
            System.out.print(entrada.getKey() + " -> ");
            List<Arista<T>> vecinos = entrada.getValue();
            if (vecinos.isEmpty()) {
                System.out.println("(sin vecinos)");
            } else {
                for (int i = 0; i < vecinos.size(); i++) {
                    System.out.print(vecinos.get(i));
                    if (i < vecinos.size() - 1) System.out.print(", ");
                }
                System.out.println();
            }
        }
    }
}
