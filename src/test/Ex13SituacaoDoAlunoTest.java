package test;

import dominio.Aluno;

// Exercício 13
public class Ex13SituacaoDoAlunoTest {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Ana";
        aluno1.nota01 = 9;
        aluno1.nota02 = 8;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Bruno";
        aluno2.nota01 = 6;
        aluno2.nota02 = 5;

        Aluno aluno3 = new Aluno();
        aluno3.nome = "Carla";
        aluno3.nota01 = 3;
        aluno3.nota02 = 4;

        System.out.println(aluno1.nome + ": " + aluno1.getSituacao());
        System.out.println(aluno2.nome + ": " + aluno2.getSituacao());
        System.out.println(aluno3.nome + ": " + aluno3.getSituacao());
    }
}
