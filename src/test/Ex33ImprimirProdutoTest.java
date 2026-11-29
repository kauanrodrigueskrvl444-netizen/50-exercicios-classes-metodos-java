package test;

import dominio.Produto;
import dominio.ImpressoraProduto;

// Exercício 33
public class Ex33ImprimirProdutoTest {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.nome = "Teclado";
        produto1.preco = 150;
        produto1.quantidade = 5;

        Produto produto2 = new Produto();
        produto2.nome = "Mouse";
        produto2.preco = 80;
        produto2.quantidade = 10;

        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto1);
        impressora.imprime(produto2);
    }
}
