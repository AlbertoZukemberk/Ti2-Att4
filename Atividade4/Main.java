import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;

public class AnaliseSentimento {

   
    private static final String KEY = "1234567890abcdef1234567890abcdef"; 
    private static final String ENDPOINT = "https://meu-recurso-ia-puc.cognitiveservices.azure.com/";

 
    private static final String PATH = "/language/:analyze-text?api-version=2023-04-01";

    public static void main(String[] args) {
        try {
         
            String textoParaAnalise = "Estou muito feliz com o resultado deste exercício de nuvem!";

     
            String jsonInput = "{"
                    + "\"kind\": \"SentimentAnalysis\","
                    + "\"parameters\": { \"modelVersion\": \"latest\" },"
                    + "\"analysisInput\": {"
                    + "  \"documents\": ["
                    + "    { \"id\": \"1\", \"language\": \"pt\", \"text\": \"" + textoParaAnalise + "\" }"
                    + "  ]"
                    + "}"
                    + "}";

            System.out.println("--- Iniciando Aplicação Cognitiva ---");

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(ENDPOINT + PATH))
                    .header("Content-Type", "application/json")
                    .header("Ocp-Apim-Subscription-Key", KEY)
                    .POST(BodyPublishers.ofString(jsonInput))
                    .build();

          
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

      
            System.out.println("Status Code: " + response.statusCode());
            System.out.println("Resposta JSON: " + response.body());

        } catch (Exception e) {
            System.out.println("Erro na execução: " + e.getMessage());
            e.printStackTrace();
        }
    }
}