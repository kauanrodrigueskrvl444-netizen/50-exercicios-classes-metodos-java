package test;

import dominio.Produto;
import dominio.Promocao;

// Exercício 48
public class Ex48PrecoPorReferenciaTest {
    public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Monitor";
        produto.preco = 900;

        System.out.println("Preço antes: R$ " + produto.preco);
        Promocao promocao = new Promocao();
        promocao.aplicarDesconto(produto, 10);
        System.out.println("Preço depois: R$ " + produto.preco);
    }
}
