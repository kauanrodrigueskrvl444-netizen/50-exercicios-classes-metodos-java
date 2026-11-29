package test;

import dominio.Carro;

// Exercício 38
public class Ex38AcelerarTest {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Civic";
        carro.velocidadeAtual = 40;

        System.out.println("Velocidade antes: " + carro.velocidadeAtual);
        carro.acelerar(30);
        System.out.println("Velocidade depois: " + carro.velocidadeAtual);
    }
}
