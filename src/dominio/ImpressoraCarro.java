package dominio;

public class ImpressoraCarro {

    // 32
    public void imprime(Carro carro) {
        System.out.println("Nome: " + carro.nome);
        System.out.println("Modelo: " + carro.modelo);
        System.out.println("Ano: " + carro.ano);
        System.out.println("Velocidade atual: " + carro.velocidadeAtual + " km/h");
        System.out.println("----------");
    }

    // 50: imprime os dados e se o carro passou do limite da via
    public void imprimir(Carro carro, int limiteDaVia) {
        System.out.println("Nome: " + carro.nome);
        System.out.println("Modelo: " + carro.modelo);
        System.out.println("Ano: " + carro.ano);
        System.out.println("Velocidade atual: " + carro.velocidadeAtual + " km/h");
        System.out.println("Limite da via: " + limiteDaVia + " km/h");
        System.out.println(carro.gerarMensagemMulta(limiteDaVia));
        System.out.println("----------");
    }
}
