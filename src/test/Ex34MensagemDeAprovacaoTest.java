package test;

import dominio.Aluno;

// Exercício 34
public class Ex34MensagemDeAprovacaoTest {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Bruno";
        aluno.nota01 = 6;
        aluno.nota02 = 5;

        aluno.imprimirSituacao();
    }
}
