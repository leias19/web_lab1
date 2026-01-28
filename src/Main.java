import com.fastcgi.FCGIInterface;
import java.time.Duration;
import java.time.Instant;

public class Main {
    public static void main(String[] args) {

        var fcgiInterface = new FCGIInterface();

        while (fcgiInterface.FCGIaccept() >= 0) {
            Request request = new Request(FCGIInterface.request.params.getProperty("QUERY_STRING"));
            Response response = new Response();

            Instant startTime = Instant.now();
            if (Validator.validate(request)){
                String result = new Checker(request).toString();
                Instant endTime = Instant.now();
                String executionTime = String.valueOf(Duration.between(startTime, endTime).toNanos() /Math.pow(10, 6));
                System.out.println(response.getOK(result, executionTime));
            }else{
                System.out.println(response.getError("400 Bad Request"));
            }
        }
    }
}