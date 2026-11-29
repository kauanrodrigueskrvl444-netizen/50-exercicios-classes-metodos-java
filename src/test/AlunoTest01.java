package test;

import dominio.Aluno;

public class AlunoTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno();

        aluno.nome = "Kaua";
        aluno.nota01 = 10;
        aluno.nota02 = 10;

        System.out.printf("""
                Nome: %s
                Primeira nota: %.1f
                Segunda nota: %.1f
                """, aluno.nome, aluno.nota01, aluno.nota02);
    }
}
