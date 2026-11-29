package test;

import dominio.ContaBancaria;
import dominio.Banco;

// Exercício 46
public class Ex46TransferirEntreContasTest {
    public static void main(String[] args) {
        ContaBancaria origem = new ContaBancaria();
        origem.titular = "Maria";
        origem.saldo = 500;

        ContaBancaria destino = new ContaBancaria();
        destino.titular = "João";
        destino.saldo = 100;

        Banco banco = new Banco();
        banco.transferir(origem, destino, 200);
        System.out.println("Depois de transferir R$ 200:");
        System.out.println(origem.titular + ": R$ " + origem.saldo);
        System.out.println(destino.titular + ": R$ " + destino.saldo);

        System.out.println("Tentando transferir R$ 1000:");
        banco.transferir(origem, destino, 1000);
        System.out.println(origem.titular + ": R$ " + origem.saldo);
        System.out.println(destino.titular + ": R$ " + destino.saldo);
    }
}
