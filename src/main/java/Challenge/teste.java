package Challenge;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class teste {
    public static void main(String[] args) throws IOException, InterruptedException {
        String apiKey = "08bb3a402240f268e62111c12038a1b0";
        String url = "https://api.themoviedb.org/3/movie/popular?language=pt-BR&api_key=" + apiKey;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Código de status: " + response.statusCode());
        System.out.println("Resposta:");
        System.out.println(response.body());
    }

}
