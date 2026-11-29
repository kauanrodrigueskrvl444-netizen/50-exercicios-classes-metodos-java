package test;

import dominio.Carro;

// Exercício 24
public class Ex24MensagemDaMultaTest {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Civic";
        carro.velocidadeAtual = 95;

        System.out.println(carro.gerarMensagemMulta(80));
    }
}
