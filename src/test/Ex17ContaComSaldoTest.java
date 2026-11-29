package test;

import dominio.ContaBancaria;

// Exercício 17
public class Ex17ContaComSaldoTest {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Maria";
        conta.saldo = 250;

        System.out.println("A conta tem saldo? " + conta.temSaldo());
    }
}
