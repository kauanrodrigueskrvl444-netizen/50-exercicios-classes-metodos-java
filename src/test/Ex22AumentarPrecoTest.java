package test;

import dominio.Produto;

// Exercício 22
public class Ex22AumentarPrecoTest {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Fone";
        produto.preco = 100;

        System.out.println("Preço com 20% de aumento: R$ " + produto.aumentarPreco(20));
    }
}
