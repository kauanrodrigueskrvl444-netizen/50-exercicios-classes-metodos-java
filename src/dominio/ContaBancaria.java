package dominio;

public class ContaBancaria {
    public String titular;
    public int numeroConta;
    public double saldo;

    // 17
    public boolean temSaldo() {
        return saldo > 0;
    }

    // 26
    public boolean podeSacar(double valorSaque) {
        return valorSaque <= saldo;
    }

    // 36
    public void depositar(double valor) {
        saldo += valor;
    }

    // 37
    public void sacar(double valor) {
        if (podeSacar(valor)) {
            saldo -= valor;
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}
