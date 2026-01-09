package Challenge;

public class Filme {
    private String titulo;
    private String urlImagem;
    private String ano;
    private String nota;

    public Filme(String titulo, String urlImagem, String ano, String nota){
        this.titulo = titulo;
        this.urlImagem = urlImagem;
        this.ano = ano;
        this.nota = nota;

    }

    public String getTitulo() {
        return titulo;
    }

    public String getAno() {
        return ano;
    }

    public String getUrlImagem() {
        return urlImagem;
    }

    public String getNota() {
        return nota;
    }


}
