package test;

import dominio.Funcionario;

// Exercício 28
public class Ex28BonusDoFuncionarioTest {
    public static void main(String[] args) {
        Funcionario funcionario = new Funcionario();
        funcionario.nome = "Paulo";
        funcionario.salario = 3000;

        System.out.println("Bônus de 10%: R$ " + funcionario.calcularBonus(10));
    }
}
