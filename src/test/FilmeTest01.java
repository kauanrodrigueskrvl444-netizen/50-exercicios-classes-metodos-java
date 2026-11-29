package test;

import dominio.Filme;

public class FilmeTest01 {
    public static void main(String[] args) {
        Filme filme = new Filme();

        filme.titulo = "Genio indomavel";
        filme.genero = "Drama";
        filme.duracaoMinutos = 126;
        filme.classificacaoIndicativa = 14;

        System.out.printf("""
                Titulo: %s
                Genero: %s
                Duração Minutos: %d
                Classificação Indicativa: %d
                """, filme.titulo, filme.genero, filme.duracaoMinutos, filme.classificacaoIndicativa);
    }
}
