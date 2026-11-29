package test;

import dominio.Celular;

// Exercício 20
public class Ex20CelularPremiumTest {
    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "S25";
        celular1.preco = 4500;

        Celular celular2 = new Celular();
        celular2.marca = "Motorola";
        celular2.modelo = "G54";
        celular2.preco = 1200;

        System.out.println(celular1.marca + " " + celular1.modelo + " é premium? " + celular1.isPremium());
        System.out.println(celular2.marca + " " + celular2.modelo + " é premium? " + celular2.isPremium());
    }
}
