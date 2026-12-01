import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
//Imports
public class Main {
    public static void main(String[] args) throws Exception {
        String id;
        String helpMessage = "Input a card name to return price";
        String apiKey = "tcg_live_d896c7ed995cbfade109dca0eb68384ddc3f28c5";
        //My api key do not steal pls
        if (args.length > 0) {
            id = args[0];
        } else {
            throw new Exception(helpMessage);
        }
        //If card name is put in, stores it as id
        //Search cards
        if (args.length == 1) {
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
            //Establish connection and get response
            if (response.statusCode() >= 200 &&
                    response.statusCode() < 300) {
                ArrayList<String> names = CardParser.getCardNames(response);
                ArrayList<String> prices = CardParser.getCardPrices(response);
                ArrayList<String> sets = CardParser.getCardSet(response);
                ArrayList<String> ids = CardParser.getCardIDs(response);
                for (int i = 0; i < names.size(); i++) {
                    System.out.println(names.get(i));
                    System.out.println(sets.get(i));
                    System.out.println("Price: " + prices.get(i));
                    System.out.println("ID: " + ids.get(i));
                }
                //Get info from response and returns it to user

            } else {

                System.out.println(
                        "Request failed: " + response.statusCode()
                );
            }
            //triggers if card doesn't exist
        }
        //Get price changes
        if (args.length > 1) {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.tcgapi.dev/v1/cards/" + id + "/prices"))
                    .header("X-API-Key", apiKey)
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );
            //Establish connection and get response
            if (response.statusCode() >= 200 &&
                    response.statusCode() < 300) {
                System.out.println(CardParser.getPriceChange(response) + "% in last 7 days");
                //Get info from response and returns it to user

            } else {

                System.out.println(
                        "Request failed: " + response.statusCode()
                );
            }
            //triggers if card doesn't exist
        }
    }
}
