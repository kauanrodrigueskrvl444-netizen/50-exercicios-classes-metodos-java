package dominio;

// 47
public class Oficina {
    public void trocarVelocidades(Carro carro1, Carro carro2) {
        double temporaria = carro1.velocidadeAtual;
        carro1.velocidadeAtual = carro2.velocidadeAtual;
        carro2.velocidadeAtual = temporaria;
    }
}
