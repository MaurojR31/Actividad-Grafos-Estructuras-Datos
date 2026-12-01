public class Main {
    public static void main(String[] args) {
        // CASO 1: red social no dirigida y sin pesos.
        Grafo<String> social = new Grafo<>(false);
        for (String persona : new String[]{"Ana", "Luis", "Marta", "Juan", "Sofia", "Pedro"})
            social.agregarVertice(persona);
        social.agregarArista("Ana", "Luis");
        social.agregarArista("Ana", "Marta");
        social.agregarArista("Luis", "Juan");
        social.agregarArista("Luis", "Sofia");
        social.agregarArista("Marta", "Sofia");
        social.agregarArista("Juan", "Pedro");
        social.agregarArista("Sofia", "Pedro");

        System.out.println("=== 1. RED SOCIAL (NO DIRIGIDO) ===");
        social.imprimirListaAdyacencia();
        System.out.println("BFS desde Ana: " + Recorridos.bfs(social, "Ana"));
        System.out.println("DFS desde Ana: " + Recorridos.dfs(social, "Ana"));

        // CASO 2: conexiones dirigidas entre ciudades, sin pesos.
        Grafo<String> ciudades = new Grafo<>(true);
        String[] nombres = {"Cali", "Palmira", "Jamundi", "Buga", "Buenaventura"};
        for (String ciudad : nombres) ciudades.agregarVertice(ciudad);
        ciudades.agregarArista("Cali", "Palmira");
        ciudades.agregarArista("Cali", "Jamundi");
        ciudades.agregarArista("Palmira", "Buga");
        ciudades.agregarArista("Jamundi", "Buga");
        ciudades.agregarArista("Buga", "Buenaventura");
        ciudades.agregarArista("Buenaventura", "Palmira");

        System.out.println("\n=== 2. CONEXIONES ENTRE CIUDADES (DIRIGIDO) ===");
        ciudades.imprimirListaAdyacencia();
        System.out.println("BFS desde Cali: " + Recorridos.bfs(ciudades, "Cali"));
        System.out.println("DFS desde Cali: " + Recorridos.dfs(ciudades, "Cali"));

        // CASO 3: rutas de envio dirigidas y ponderadas. Peso en miles de COP.
        Grafo<String> envios = new Grafo<>(true);
        for (String ciudad : nombres) envios.agregarVertice(ciudad);
        envios.agregarArista("Cali", "Palmira", 35);
        envios.agregarArista("Cali", "Jamundi", 20);
        envios.agregarArista("Palmira", "Buga", 25);
        envios.agregarArista("Palmira", "Buenaventura", 130);
        envios.agregarArista("Jamundi", "Buga", 40);
        envios.agregarArista("Jamundi", "Buenaventura", 100);
        envios.agregarArista("Buga", "Buenaventura", 80);
        envios.agregarArista("Buenaventura", "Palmira", 150);

        System.out.println("\n=== 3. RUTAS DE ENVIO (DIRIGIDO Y PONDERADO) ===");
        envios.imprimirListaAdyacencia();
        Dijkstra.Resultado<String> ruta = Dijkstra.caminoMinimo(envios, "Cali", "Buenaventura");
        if (ruta.existeRuta()) {
            System.out.println("Ruta de menor costo: " + ruta.getCamino());
            System.out.println("Costo total: " + ruta.getCosto() + " miles de COP");
        } else {
            System.out.println("No existe una ruta entre las ciudades indicadas.");
        }
    }
}
