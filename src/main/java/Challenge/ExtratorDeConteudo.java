package Challenge;

import java.util.ArrayList;
import java.util.List;

/* LISTA DE AFAZERES
*
*
*
* */



public class ExtratorDeConteudo {

    public List<Filme> extrairConteudos (String json) {
        List<Filme> filmes = new ArrayList<>();

        int inicioArray = json.indexOf("[");
        int fimArray = json.indexOf("]");

        //APAGAR DEPOIS
        if (inicioArray == -1 || fimArray == -1) {
            System.out.println("Array JSON não encontrado.");
            return List.of();
        }
        String jsonArray = json.substring(inicioArray + 1, fimArray);

        String[] filmesSeparados = jsonArray.split("\\},\\{");


        for (String filmeJson : filmesSeparados) {
            filmeJson = filmeJson.replace("{", "").replace("}", "");

            String titulo = extrairValor(filmeJson, "\"title\":\"");
            String imagem = extrairValor(filmeJson, "\"poster_path\":\"");
            String nota = extrairValor(filmeJson, "\"vote_average\":");
            String ano = extrairValor(filmeJson, "\"release_date\":\"");

            Filme filme = new Filme(titulo, imagem, nota, ano);
            filmes.add(filme);
        }

        return filmes;
    }


//    private String extrairValor(String json, String chave) {
//        int indice = json.indexOf(chave);
//        if (indice == -1)
//            return "n/a" ;
//        int inicio = indice + chave.length();
//        int fim = json.indexOf("\"", inicio);
//        if (fim == -1) fim = json.indexOf("," , inicio);
//        if (fim == -1) fim = json.length();
//        return json.substring(inicio, fim).replace("\"", "");
//
//    }

    private String extrairValor(String json, String chave) {
        System.out.println("DEBUG >>> Procurando '" + chave + "' em: " + json);

        int inicio = json.indexOf(chave);
        if (inicio == -1) return "n/a";

        inicio += chave.length();


        if (json.charAt(inicio) == '"') {
            inicio++; // pula aspas
            int fim = json.indexOf("\"", inicio);
            if (fim == -1) return "n/a";
            return json.substring(inicio, fim);
        } else {

            int fim = json.indexOf(",", inicio);
            if (fim == -1) fim = json.indexOf("}", inicio);
            if (fim == -1) return "n/a";
            return json.substring(inicio, fim).trim();
        }
    }


}
