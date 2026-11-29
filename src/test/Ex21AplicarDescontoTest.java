package test;

import dominio.Produto;

// Exercício 21
public class Ex21AplicarDescontoTest {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Fone";
        produto.preco = 100;

        System.out.println("Preço com 10% de desconto: R$ " + produto.aplicarDesconto(10));
    }
}
