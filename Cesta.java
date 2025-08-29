package produto;

public class Cesta {
    private Produto[] produtos;
    private int ocupados;

    public Cesta() {
        produtos = new Produto[12];
        ocupados = 0;
    }

    public void adicionarItem(Produto p) {
        if (ocupados < produtos.length) {
            produtos[ocupados] = p;
            ocupados++;
            System.out.println("Produto adicionado à cesta!");
        } else {
            System.out.println("A cesta está cheia. Não é possível adicionar mais produtos.");
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < ocupados; i++) {
            Produto p = produtos[i];
            total += p.getPreco() * p.getQtde();
        }
        return total;
    }

    public void listarCesta() {
        if (ocupados == 0) {
            System.out.println("A cesta está vazia.");
            return;
        }

        System.out.println("--- Conteúdo da Cesta ---");
        for (int i = 0; i < ocupados; i++) {
            System.out.println(produtos[i]);
        }
        System.out.printf("Total da cesta: R$ %.2f%n", calcularTotal());
    }

    public void limparCesta() {
        ocupados = 0;
        System.out.println("Cesta esvaziada com sucesso.");
    }
}
