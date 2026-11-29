package test;

import dominio.Livro;

public class LivroTest01 {
    public static void main(String[] args) {
        Livro livro01 = new Livro();
        Livro livro02 = new Livro();

        livro01.titulo = "Kaua perdido em marte";
        livro01.autor = "Kaua";
        livro01.numeroPaginas = 250;
        livro01.preco = 20;

        livro02.titulo = "Kaua e o cachorro com poderes";
        livro02.autor = "Kaua";
        livro02.numeroPaginas = 120;
        livro02.preco = 15;

        System.out.printf("""
                Titulo: %s
                Autor: %s
                Numero de paginas: %d
                Preço: %.2f
                """, livro01.titulo, livro01.autor, livro01.numeroPaginas, livro01.preco);

        System.out.println("-----------");

        System.out.printf("""
                Titulo: %s
                Autor: %s
                Numero de paginas: %d
                Preço: %.2f
                """, livro02.titulo, livro02.autor, livro02.numeroPaginas, livro02.preco);
    }
}
