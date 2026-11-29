package test;

import dominio.Aluno;

// Exercício 40
public class Ex40AtualizarNotasTest {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();
        aluno.nome = "Carla";
        aluno.nota01 = 4;
        aluno.nota02 = 5;

        System.out.println("Média antiga: " + aluno.calcularMedia());
        aluno.atualizarNotas(8, 9);
        System.out.println("Nova média: " + aluno.calcularMedia());
    }
}
