package test;

import dominio.Carro;
import dominio.Oficina;

// Exercício 47
public class Ex47TrocarVelocidadesTest {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.nome = "Civic";
        carro1.velocidadeAtual = 90;

        Carro carro2 = new Carro();
        carro2.nome = "Gol";
        carro2.velocidadeAtual = 40;

        System.out.println("Antes: " + carro1.nome + " " + carro1.velocidadeAtual + " | " + carro2.nome + " " + carro2.velocidadeAtual);
        Oficina oficina = new Oficina();
        oficina.trocarVelocidades(carro1, carro2);
        System.out.println("Depois: " + carro1.nome + " " + carro1.velocidadeAtual + " | " + carro2.nome + " " + carro2.velocidadeAtual);
    }
}
