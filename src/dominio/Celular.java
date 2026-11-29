package dominio;

public class Celular {
    public String marca;
    public String modelo;
    public int armazenamento;
    public double preco;

    // 20
    public boolean isPremium() {
        return preco >= 4000;
    }
}
