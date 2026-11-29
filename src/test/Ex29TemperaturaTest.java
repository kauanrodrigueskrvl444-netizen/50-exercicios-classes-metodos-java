package test;

import dominio.Termometro;

// Exercício 29
public class Ex29TemperaturaTest {
    public static void main(String[] args) {
        Termometro termometro = new Termometro();
        termometro.temperaturaAtual = 38.5;

        System.out.println("Passou de 37.5 graus? " + termometro.passouDoLimite(37.5));
    }
}
