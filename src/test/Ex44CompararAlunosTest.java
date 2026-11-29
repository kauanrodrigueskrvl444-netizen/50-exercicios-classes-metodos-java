package test;

import dominio.Aluno;
import dominio.ComparadorAluno;

// Exercício 44
public class Ex44CompararAlunosTest {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Ana";
        aluno1.nota01 = 7;
        aluno1.nota02 = 8;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Bruno";
        aluno2.nota01 = 9;
        aluno2.nota02 = 9;

        ComparadorAluno comparador = new ComparadorAluno();
        Aluno melhor = comparador.retornarAlunoComMaiorMedia(aluno1, aluno2);
        System.out.println("Aluno com maior média: " + melhor.nome + " (" + melhor.calcularMedia() + ")");
    }
}
