package test;

import dominio.Pessoa;

// Exercício 25
public class Ex25VerificarMaioridadeTest {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.nome = "Lucas";
        pessoa.idade = 17;

        System.out.println(pessoa.nome + " é maior de idade? " + pessoa.isMaiorDeIdade(18));
    }
}
