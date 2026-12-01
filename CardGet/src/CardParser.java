import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.http.HttpResponse;
import java.util.ArrayList;
//Imports

public class CardParser {
    //Returns card prices as arraylist
    public static ArrayList<String> getCardPrices(HttpResponse<String> response) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());
        JsonNode dataArray = root.path("data");
        ArrayList<String> cardPrices = new ArrayList<>();
        if (dataArray.isArray()) {
            for (JsonNode card : dataArray) {
                if (card.hasNonNull("market_price")) {
                    cardPrices.add(card.get("market_price").asText());
                } else {
                    cardPrices.add("Null");
                }
            }
        }
        return cardPrices;
    }
    //Returns card ids as arraylist
    public static ArrayList<String> getCardIDs(HttpResponse<String> response) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());
        JsonNode dataArray = root.path("data");
        ArrayList<String> cardIDs = new ArrayList<>();
        if (dataArray.isArray()) {
            for (JsonNode card : dataArray) {
                if (card.hasNonNull("id")) {
                    cardIDs.add(card.get("id").asText());
                } else {
                    cardIDs.add("Null");
                }
            }
        }
        return cardIDs;
    }
    //Returns card sets as arraylist
    public static ArrayList<String> getCardSet(HttpResponse<String> response) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());
        JsonNode dataArray = root.path("data");

        ArrayList<String> cardSets = new ArrayList<>();
        if (dataArray.isArray()) {
            for (JsonNode card : dataArray) {
                if (card.hasNonNull("set_name")) {
                    cardSets.add(card.get("set_name").asText());
                } else {
                    cardSets.add("Null");
                }
            }
        }
        return cardSets;
    }
    //Returns card names as arraylist
    public static ArrayList<String> getCardNames(HttpResponse<String> response) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());
        JsonNode dataArray = root.path("data");

        ArrayList<String> cardNames = new ArrayList<>();
        if (dataArray.isArray()) {
            for (JsonNode card : dataArray) {
                if (card.hasNonNull("name")) {
                    cardNames.add(card.get("name").asText());
                }
            }
        }
        return cardNames;
    }
    public static String getPriceChange(HttpResponse<String> response) throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.body());
        JsonNode dataArray = root.path("data");
        if (dataArray.isArray()) {
            for (JsonNode card : dataArray) {
                if (card.hasNonNull("price_change_7d")) {
                    return card.get("price_change_7d").asText();
                } else {
                    return "Null";
                }
            }
        }
        return "Null";
    }
}