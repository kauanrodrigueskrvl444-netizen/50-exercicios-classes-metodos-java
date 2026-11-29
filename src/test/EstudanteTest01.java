package test;

import dominio.Estudante;

public class EstudanteTest01 {
    public static void main(String[] args) {
        Estudante estudante = new Estudante();

        estudante.nome = "Kaua";
        estudante.sexo = 'M';
        estudante.idade = 18;

        System.out.printf("""
                Nome: %s
                Sexo: %c
                Idade: %d
                """, estudante.nome, estudante.sexo, estudante.idade);
    }
}
