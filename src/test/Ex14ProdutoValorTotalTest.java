package test;

import dominio.Produto;

// Exercício 14
public class Ex14ProdutoValorTotalTest {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Teclado";
        produto.preco = 150;
        produto.quantidade = 4;

        System.out.println("Valor total em estoque: R$ " + produto.calcularValorTotal());
    }
}
