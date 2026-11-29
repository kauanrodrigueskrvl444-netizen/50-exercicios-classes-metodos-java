package test;

import dominio.Produto;
import dominio.CadastroProduto;
import dominio.ImpressoraProduto;

// Exercício 43
public class Ex43CadastrarProdutoTest {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        Produto produto2 = new Produto();

        CadastroProduto cadastro = new CadastroProduto();
        cadastro.cadastrar(produto1, "Teclado", 150, 5);
        cadastro.cadastrar(produto2, "Monitor", 900, 2);

        ImpressoraProduto impressora = new ImpressoraProduto();
        impressora.imprime(produto1);
        impressora.imprime(produto2);
    }
}
