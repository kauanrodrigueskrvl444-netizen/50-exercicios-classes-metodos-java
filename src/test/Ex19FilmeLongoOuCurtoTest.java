package test;

import dominio.Filme;

// Exercício 19
public class Ex19FilmeLongoOuCurtoTest {
    public static void main(String[] args) {
        Filme filme = new Filme();
        filme.titulo = "Oppenheimer";
        filme.duracaoMinutos = 180;

        System.out.println(filme.titulo + " é longo? " + filme.isFilmeLongo());
    }
}
