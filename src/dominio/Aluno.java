package dominio;

public class Aluno {
    public String nome;
    public double nota01;
    public double nota02;

    // 11
    public double calcularMedia() {
        return (nota01 + nota02) / 2;
    }

    // 12
    public boolean isAprovado() {
        return calcularMedia() >= 7;
    }

    // 13
    public String getSituacao() {
        double media = calcularMedia();
        if (media >= 7) {
            return "Aprovado";
        } else if (media >= 5) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }

    // 34
    public void imprimirSituacao() {
        System.out.println(getSituacao());
    }

    // 40
    public void atualizarNotas(double novaNota1, double novaNota2) {
        this.nota01 = novaNota1;
        this.nota02 = novaNota2;
    }
}
