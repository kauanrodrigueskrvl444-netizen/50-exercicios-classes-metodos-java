package test;

import dominio.Professor;

public class ProfessorTest01 {
    public static void main(String[] args) {
        Professor professor = new Professor();

        professor.nome = "Kaua";
        professor.disciplina = "Matematica";
        professor.idade = 18;
        professor.salario = 5000;

        System.out.printf("""
                Nome: %s
                Disciplina: %s
                Idade: %d
                Salario: %.2f
                """, professor.nome, professor.disciplina, professor.idade, professor.salario);

    }
}
