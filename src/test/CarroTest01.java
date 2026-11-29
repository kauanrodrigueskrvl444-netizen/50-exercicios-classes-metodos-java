package test;

import dominio.Carro;

public class CarroTest01 {
    public static void main(String[] args) {
        Carro carro = new Carro();

        carro.nome = "Ferrari";
        carro.modelo = "F80";
        carro.ano = 2026;

        System.out.printf("""
                Nome: %s
                Modelo: %s
                Ano: %d
                """, carro.nome, carro.modelo, carro.ano);
    }
}
