package dominio;

public class Filme {
    public String titulo;
    public String genero;
    public int duracaoMinutos;
    public int classificacaoIndicativa;

    // 19
    public boolean isFilmeLongo() {
        return duracaoMinutos > 120;
    }
}
