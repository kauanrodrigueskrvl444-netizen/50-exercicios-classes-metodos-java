package test;

import dominio.Produto;
import dominio.ComparadorProduto;

// Exercício 45
public class Ex45CompararProdutosTest {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Teclado";
        produto1.preco = 150;

        Produto produto2 = new Produto();
        produto2.nome = "Monitor";
        produto2.preco = 900;

        ComparadorProduto comparador = new ComparadorProduto();
        Produto maisCaro = comparador.retornarProdutoMaisCaro(produto1, produto2);
        System.out.println("Produto mais caro: " + maisCaro.nome);
    }
}
