package test;

import dominio.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args) {
        ContaBancaria contaBancaria = new ContaBancaria();

        contaBancaria.titular = "Kaua";
        contaBancaria.numeroConta = 2093-9334-49;
        contaBancaria.saldo = 1000000;

        System.out.printf("""
                Titular: %s
                Numero da conta: %d
                Saldo: %.2f
                """, contaBancaria.titular, contaBancaria.numeroConta, contaBancaria.saldo);
    }
}
