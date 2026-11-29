package dominio;

public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    // 14
    public double calcularValorTotal() {
        return preco * quantidade;
    }

    // 15
    public String verificarCategoria() {
        if (preco >= 1000) {
            return "Produto caro";
        }
        return "Produto barato";
    }

    // 21: calcula e retorna o preço com desconto, sem alterar o preço do produto
    public double aplicarDesconto(double porcentagem) {
        return preco - (preco * porcentagem / 100);
    }

    // 22: calcula e retorna o preço com aumento, sem alterar o preço do produto
    public double aumentarPreco(double porcentagem) {
        return preco + (preco * porcentagem / 100);
    }

    // 27
    public double calcularFrete(double taxaFrete) {
        return preco + taxaFrete;
    }

    // 30
    public boolean estoqueBaixo(int quantidadeMinima) {
        return quantidade < quantidadeMinima;
    }
}
