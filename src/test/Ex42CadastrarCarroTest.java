package test;

import dominio.Carro;
import dominio.CadastroCarro;
import dominio.ImpressoraCarro;

// Exercício 42
public class Ex42CadastrarCarroTest {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro1, "Civic", "EXL", 2020, 90);
        cadastro.cadastrar(carro2, "Gol", "1.0", 2008, 50);

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprime(carro1);
        impressora.imprime(carro2);
    }
}
