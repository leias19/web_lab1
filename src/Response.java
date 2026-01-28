import java.nio.charset.StandardCharsets;

public class Response {
    static String HTTP_RESPONSE = """
            HTTP/1.1 200 OK
            Content-Type: application/json
            Content-Length: %d
            
            %s
            """;

    static String HTTP_ERROR = """
            HTTP/1.1 400 Bad Request
            Content-Type: application/json
            Content-Length: %d
            
            %s
            """;
    static String RESULT_JSON = """
            {
                "hit": "%s",
                "exec_time": "%s"
            }
            """;
    static String ERROR_JSON = """
            {
                "reason": "%s"
            }
            """;
    public Response() {}

    public String getOK(String result, String execTime) {
        String json = String.format(RESULT_JSON, result, execTime);
        return String.format(HTTP_RESPONSE, json.getBytes(StandardCharsets.UTF_8).length + 2, json);
    }
    public String getError(String error) {
        String json = String.format(ERROR_JSON, error);
        return String.format(HTTP_ERROR, json.getBytes(StandardCharsets.UTF_8).length + 2, json);
    }

}
