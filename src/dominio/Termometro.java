package dominio;

// 29
public class Termometro {
    public double temperaturaAtual;

    public boolean passouDoLimite(double temperaturaLimite) {
        return temperaturaAtual > temperaturaLimite;
    }
}
