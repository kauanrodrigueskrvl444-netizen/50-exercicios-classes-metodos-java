package test;

import dominio.Estudante;
import dominio.CadastroEstudante;
import dominio.ImpressoraEstudante;

// Exercício 41
public class Ex41CadastrarEstudanteTest {
    public static void main(String[] args) {
        Estudante estudante1 = new Estudante();
        Estudante estudante2 = new Estudante();

        CadastroEstudante cadastro = new CadastroEstudante();
        cadastro.cadastrar(estudante1, "Ana", 19, 'F');
        cadastro.cadastrar(estudante2, "Pedro", 21, 'M');

        ImpressoraEstudante impressora = new ImpressoraEstudante();
        impressora.imprime(estudante1);
        impressora.imprime(estudante2);
    }
}
