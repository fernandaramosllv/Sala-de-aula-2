public class Produto {

    String nome;
    double preco;
    int quantidade;

/// Construtor
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

/// Métodos da atividade 4

    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco -= preco * percentual / 100;
            System.out.println("Desconto aplicado: " + percentual + "%");
        } else {
            System.out.println("Percentual de desconto inválido.");
        }
    }

    public void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Valor do estoque: R$ %.2f%n", calcularValorEstoque());
        System.out.println("----------------------------");
    }

/// Métodos da atividade 12

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
            System.out.println("Entrada de estoque: " + quantidade);
        } else {
            System.out.println("Quantidade inválida.");
        }
    }

    public void retirarEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
            System.out.println("Saída de estoque: " + quantidade);
        } else {
            System.out.println("Estoque insuficiente ou quantidade inválida.");
        }
    }

    public void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("----------------------------");
    }
}