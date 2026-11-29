package test;

import dominio.ContaBancaria;

// Exercício 26
public class Ex26LimiteDeSaqueTest {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Maria";
        conta.saldo = 500;

        System.out.println("Pode sacar R$ 200? " + conta.podeSacar(200));
        System.out.println("Pode sacar R$ 500? " + conta.podeSacar(500));
        System.out.println("Pode sacar R$ 800? " + conta.podeSacar(800));
    }
}
