package test;

import dominio.Estudante;
import dominio.ImpressoraEstudante;

// Exercício 31
public class Ex31ImprimirEstudanteTest {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        estudante1.nome = "Ana";
        estudante1.idade = 19;
        estudante1.sexo = 'F';

        Estudante estudante2 = new Estudante();
        estudante2.nome = "Pedro";
        estudante2.idade = 21;
        estudante2.sexo = 'M';

        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante1);
        impressora.imprime(estudante2);
    }
}
