package test;

import dominio.Aluno;
import dominio.Secretaria;

// Exercício 49
public class Ex49AtualizarSituacaoTest {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Carla";
        aluno.nota01 = 3;
        aluno.nota02 = 4;

        System.out.println("Situação antes: " + aluno.getSituacao());
        Secretaria secretaria = new Secretaria();
        secretaria.atualizarAluno(aluno, 7, 8);
        System.out.println("Situação depois: " + aluno.getSituacao());
    }
}
