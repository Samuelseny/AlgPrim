import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

public class PrimSistAgua {

    public static class Edge {
        int destino;
        int peso;

        public Edge(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    public static void prim(ArrayList<ArrayList<Edge>> grafo, String[] locais) {
        int V = locais.length;

        PriorityQueue<int[]> fila =
                new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        boolean[] visitado = new boolean[V];
        int custoTotal = 0;
        int verticesVisitados = 0;

        fila.add(new int[]{0, 0, -1});

        System.out.println("=== SISTEMA DE DISTRIBUIÇÃO DE ÁGUA ===\n");
        System.out.println("Conexões escolhidas:\n");

        while (!fila.isEmpty()) {
            int[] atual = fila.poll();
            int peso = atual[0];
            int u = atual[1];
            int origem = atual[2];

            if (visitado[u]) {
                continue;
            }

            visitado[u] = true;
            verticesVisitados++;
            custoTotal += peso;

            if (origem != -1) {
                System.out.println(
                        locais[origem] + " -> " + locais[u] + " | Custo: R$ " + (peso * 1000)
                );
            }

            for (Edge vizinho : grafo.get(u)) {
                if (!visitado[vizinho.destino]) {
                    fila.add(new int[]{vizinho.peso, vizinho.destino, u});
                }
            }
        }

        if (verticesVisitados != V) {
            System.out.println("\nErro: a rede não conecta todos os locais.");
            return;
        }

        System.out.println("\nCusto Total da Rede: R$ " + (custoTotal * 1000));
    }

    public static void adicionarAresta(ArrayList<ArrayList<Edge>> grafo, int u, int v, int peso) {
        grafo.get(u).add(new Edge(v, peso));
        grafo.get(v).add(new Edge(u, peso));
    }
}