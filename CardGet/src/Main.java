import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
//Imports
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
            .uri(URI.create("https://api.tcgapi.dev/v1/cards/tcgplayer/" + id))
            .header("X-API-Key",  apiKey)
            .GET()
            .build();

    HttpResponse<String> response = client.send(
            request,
            HttpResponse.BodyHandlers.ofString()
    );

    if (response.statusCode() >= 200 &&
            response.statusCode() < 300) {

        System.out.println(response.body());

    } else {

        System.out.println(
                "Request failed: " + response.statusCode()
        );
    }
}
