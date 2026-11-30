import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
//Imports
public class Main {
    public static void main(String[] args) throws Exception {
        String id;
        String helpMessage = "Input a card name to return price";
        String apiKey = "tcg_live_d896c7ed995cbfade109dca0eb68384ddc3f28c5";
        if (args.length > 0) {
            id = args[0];
        } else {
            throw new Exception(helpMessage);
        }
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://api.tcgapi.dev/v1/search?q=" + id))
                .header("X-API-Key", apiKey)
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        if (response.statusCode() >= 200 &&
                response.statusCode() < 300) {
            ArrayList<String> names = CardParser.getCardNames(response);
            ArrayList<String> prices = CardParser.getCardPrices(response);
            ArrayList<String> sets = CardParser.getCardSet(response);
            for (int i = 0; i < names.size(); i++) {
                System.out.println(names.get(i));
                System.out.println(sets.get(i));
                System.out.println(prices.get(i));
            }

        } else {

            System.out.println(
                    "Request failed: " + response.statusCode()
            );
        }
    }
}
