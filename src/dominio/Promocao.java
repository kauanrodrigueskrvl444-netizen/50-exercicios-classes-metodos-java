package dominio;

// 48: aqui o preço do produto recebido muda de verdade, porque o objeto é passado por referência
public class Promocao {
    public void aplicarDesconto(Produto produto, double porcentagem) {
        produto.preco = produto.preco - (produto.preco * porcentagem / 100);
    }
}
