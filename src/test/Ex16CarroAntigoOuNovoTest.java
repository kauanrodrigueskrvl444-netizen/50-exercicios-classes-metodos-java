package test;

import dominio.Carro;

// Exercício 16
public class Ex16CarroAntigoOuNovoTest {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Fusca";
        carro1.ano = 1985;

        Carro carro2 = new Carro();
        carro2.nome = "Onix";
        carro2.ano = 2022;

        System.out.println(carro1.nome + ": " + carro1.verificarIdadeDoCarro());
        System.out.println(carro2.nome + ": " + carro2.verificarIdadeDoCarro());
    }
}
