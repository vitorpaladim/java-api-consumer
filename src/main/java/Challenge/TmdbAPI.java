package Challenge;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class TmdbAPI {
    public static void main(String[] args) throws Exception{
        String apiKey = "08bb3a402240f268e62111c12038a1b0" ;

        String url = "https://api.themoviedb.org/3/movie/popular?api_key=" + apiKey + "&language=pt-BR&page=1" ;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create((url)))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        String json = response.body();

        ExtratorDeConteudo extrator = new ExtratorDeConteudo();
        List<Filme> filmes = extrator.extrairConteudos(json);

        for (Filme filme : filmes){
            System.out.println("TÍTULO: " + filme.getTitulo());
            System.out.println("ANO: " + filme.getAno());
            System.out.println("NOTA: " + filme.getNota());
            System.out.println("POSTER: " + filme.getUrlImagem());
            System.out.println("====================================");
        }





    }


}