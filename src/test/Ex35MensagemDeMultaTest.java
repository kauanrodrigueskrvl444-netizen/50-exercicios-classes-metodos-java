package test;

import dominio.Carro;

// Exercício 35
public class Ex35MensagemDeMultaTest {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.velocidadeAtual = 100;

        Carro carro2 = new Carro();
        carro2.velocidadeAtual = 70;

        carro1.imprimirMulta(80);
        carro2.imprimirMulta(80);
    }
}
