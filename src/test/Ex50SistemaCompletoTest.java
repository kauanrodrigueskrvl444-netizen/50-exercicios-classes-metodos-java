package test;

import dominio.Carro;
import dominio.CadastroCarro;
import dominio.ImpressoraCarro;

// Exercício 50
public class Ex50SistemaCompletoTest {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        CadastroCarro cadastro = new CadastroCarro();
        cadastro.cadastrar(carro1, "Civic", "EXL", 2020, 95);
        cadastro.cadastrar(carro2, "Gol", "1.0", 2008, 60);

        int limiteDaVia = 80;
        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprimir(carro1, limiteDaVia);
        impressora.imprimir(carro2, limiteDaVia);
    }
}
