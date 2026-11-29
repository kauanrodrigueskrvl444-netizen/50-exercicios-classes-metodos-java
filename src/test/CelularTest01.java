package test;

import dominio.Celular;

public class CelularTest01 {
    public static void main(String[] args) {
        Celular celular = new Celular();

        celular.marca = "Iphone";
        celular.modelo = "Iphone 18";
        celular.armazenamento = 256;
        celular.preco = 10000;

        System.out.printf("""
                Marca: %s
                Modelo: %s
                Armazenamento: %d
                Preço: %.2f
                """, celular.marca, celular.modelo, celular.armazenamento, celular.preco);
    }
}
