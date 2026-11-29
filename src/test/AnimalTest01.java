package test;

import dominio.Animal;

public class AnimalTest01 {
    public static void main(String[] args) {
        Animal animal = new Animal();

        animal.nome = "Leão";
        animal.especie = "Panthera leo";
        animal.idade = 10;

        System.out.printf("""
                Nome: %s
                Especie: %s
                Idade: %d
                """, animal.nome, animal.especie, animal.idade);
    }
}
