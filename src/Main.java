import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        String[] locais = {
                "Reservatório Central",
                "Bairro Centro",
                "Bairro Norte",
                "Bairro Sul",
                "Bairro Leste"
        };

        int V = locais.length;

        ArrayList<ArrayList<PrimSistAgua.Edge>> grafo = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            grafo.add(new ArrayList<>());
        }

        PrimSistAgua.adicionarAresta(grafo, 0, 1, 20);
        PrimSistAgua.adicionarAresta(grafo, 0, 3, 60);
        PrimSistAgua.adicionarAresta(grafo, 1, 2, 30);
        PrimSistAgua.adicionarAresta(grafo, 1, 3, 80);
        PrimSistAgua.adicionarAresta(grafo, 1, 4, 50);
        PrimSistAgua.adicionarAresta(grafo, 2, 4, 70);
        PrimSistAgua.adicionarAresta(grafo, 3, 4, 90);

        PrimSistAgua.prim(grafo, locais);
    }
}