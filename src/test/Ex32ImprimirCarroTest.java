package test;

import dominio.Carro;
import dominio.ImpressoraCarro;

// Exercício 32
public class Ex32ImprimirCarroTest {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Civic";
        carro1.modelo = "EXL";
        carro1.ano = 2020;
        carro1.velocidadeAtual = 90;

        Carro carro2 = new Carro();
        carro2.nome = "Gol";
        carro2.modelo = "1.0";
        carro2.ano = 2008;
        carro2.velocidadeAtual = 50;

        ImpressoraCarro impressora = new ImpressoraCarro();
        impressora.imprime(carro1);
        impressora.imprime(carro2);
    }
}
