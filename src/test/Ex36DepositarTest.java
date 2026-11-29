package test;

import dominio.ContaBancaria;

// Exercício 36
public class Ex36DepositarTest {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Maria";
        conta.saldo = 100;

        System.out.println("Saldo antes: R$ " + conta.saldo);
        conta.depositar(250);
        System.out.println("Saldo depois: R$ " + conta.saldo);
    }
}
