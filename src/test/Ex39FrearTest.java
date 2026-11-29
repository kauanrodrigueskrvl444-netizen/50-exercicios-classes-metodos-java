package test;

import dominio.Carro;

// Exercício 39
public class Ex39FrearTest {
    public static void main(String[] args) {
        Carro carro = new Carro();
        carro.nome = "Civic";
        carro.velocidadeAtual = 50;

        carro.frear(20);
        System.out.println("Depois de frear 20: " + carro.velocidadeAtual);

        carro.frear(100);
        System.out.println("Depois de frear 100 (não pode ficar negativa): " + carro.velocidadeAtual);
    }
}
