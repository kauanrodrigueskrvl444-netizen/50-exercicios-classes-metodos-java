package test;

import dominio.Livro;

// Exercício 18
public class Ex18LivroGrandeOuPequenoTest {
    public static void main(String[] args) {
        Livro livro1 = new Livro();
        livro1.titulo = "Dom Casmurro";
        livro1.numeroPaginas = 256;

        Livro livro2 = new Livro();
        livro2.titulo = "O Senhor dos Anéis";
        livro2.numeroPaginas = 1200;

        System.out.println(livro1.titulo + ": " + livro1.verificarTamanho());
        System.out.println(livro2.titulo + ": " + livro2.verificarTamanho());
    }
}
