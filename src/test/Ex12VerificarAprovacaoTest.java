package test;

import dominio.Aluno;

// Exercício 12
public class Ex12VerificarAprovacaoTest {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "João";
        aluno.nota01 = 7;
        aluno.nota02 = 8;

        System.out.println(aluno.nome + " foi aprovado? " + aluno.isAprovado());
    }
}
