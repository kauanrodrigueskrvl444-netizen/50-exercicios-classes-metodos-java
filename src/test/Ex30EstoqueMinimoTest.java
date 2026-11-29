package test;

import dominio.Produto;

// Exercício 30
public class Ex30EstoqueMinimoTest {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Caneta";
        produto.quantidade = 3;

        System.out.println("Estoque baixo (mínimo 5)? " + produto.estoqueBaixo(5));
    }
}
