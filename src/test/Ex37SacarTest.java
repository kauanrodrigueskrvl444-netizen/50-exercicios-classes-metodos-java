package test;

import dominio.ContaBancaria;

// Exercício 37
public class Ex37SacarTest {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Maria";
        conta.saldo = 300;

        conta.sacar(100);
        System.out.println("Saldo depois de sacar R$ 100: R$ " + conta.saldo);

        conta.sacar(500);
        System.out.println("Saldo depois de tentar sacar R$ 500: R$ " + conta.saldo);
    }
}
