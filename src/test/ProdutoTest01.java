package test;

import dominio.Produto;

public class ProdutoTest01 {
    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.nome = "Iphone";
        produto.preco = 9000;
        produto.quantidade = 2;

        System.out.printf("""
                Nome: %s
                Preço: %.2f
                Quantidade: %d
                """, produto.nome, produto.preco, produto.quantidade);
    }
}
