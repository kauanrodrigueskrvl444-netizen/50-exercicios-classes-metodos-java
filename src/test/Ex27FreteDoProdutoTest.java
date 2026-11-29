package test;

import dominio.Produto;

// Exercício 27
public class Ex27FreteDoProdutoTest {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Cadeira";
        produto.preco = 300;

        System.out.println("Valor final com frete: R$ " + produto.calcularFrete(25));
    }
}
