package days.Day1API;
import java.net.http.HttpResponse;

public class teste {
    public static void main(String[] args) {
        var handler = HttpResponse.BodyHandlers.ofString(); // Não deve dar erro
    }
}
