import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

class Request {
    static Map<String, String> queryPairs = new HashMap<>();

    public Request(String value) {
        queryPairs = readRequestBody(value);
    }
    private static Map<String, String> readRequestBody(String value) {
        var pairs = value.split("&");
        for (var pair : pairs) {
            var idx = pair.indexOf("=");
            queryPairs.put(URLDecoder.decode(pair.substring(0, idx), StandardCharsets.UTF_8), URLDecoder.decode(pair.substring(idx + 1), StandardCharsets.UTF_8));
        }
        return queryPairs;
    }

    public double getX() {
        return Double.parseDouble(queryPairs.get("x"));
    }

    public double getY() {
        return Double.parseDouble(queryPairs.get("y"));
    }

    public double getR() {
        return Double.parseDouble(queryPairs.get("r"));
    }
}
