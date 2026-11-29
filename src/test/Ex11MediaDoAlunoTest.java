package test;

import dominio.Aluno;

// Exercício 11
public class Ex11MediaDoAlunoTest {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Maria";
        aluno.nota01 = 8;
        aluno.nota02 = 6;

        System.out.println("Média de " + aluno.nome + ": " + aluno.calcularMedia());
    }
}
