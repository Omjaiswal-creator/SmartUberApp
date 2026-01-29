import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.*;
import java.net.InetSocketAddress;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class WebServer {

    static Map<String, String> otpStore = new ConcurrentHashMap<>();
    static Random random = new Random();

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // CORS handler
        server.createContext("/", exchange -> {
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, GET, OPTIONS");

            if (exchange.getRequestMethod().equalsIgnoreCase("OPTIONS")) {
                exchange.sendResponseHeaders(204, -1);
            }
        });

        // SEND OTP
        server.createContext("/sendOTP", exchange -> {
            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) return;

            String body = new String(exchange.getRequestBody().readAllBytes());
            String phone = body.split(":")[1].replaceAll("[^0-9]", "");

            String otp = String.valueOf(100000 + random.nextInt(900000));
            otpStore.put(phone, otp);

            System.out.println("OTP for " + phone + " = " + otp);

            respond(exchange, "{\"message\":\"OTP sent\"}");
        });

        // VERIFY OTP
        server.createContext("/verifyOTP", exchange -> {
            if (!exchange.getRequestMethod().equalsIgnoreCase("POST")) return;

            String body = new String(exchange.getRequestBody().readAllBytes());
            String[] parts = body.replaceAll("[{}\"]", "").split(",");
            String phone = parts[0].split(":")[1];
            String otp = parts[1].split(":")[1];

            String realOtp = otpStore.get(phone);

            if (otp.equals(realOtp)) {
                otpStore.remove(phone);
                respond(exchange, "{\"message\":\"OTP verified\"}");
            } else {
                respond(exchange, "{\"message\":\"Invalid OTP\"}");
            }
        });

        server.start();
        System.out.println("✅ Backend running on http://localhost:8080");
    }

    private static void respond(HttpExchange exchange, String response) throws IOException {
        exchange.sendResponseHeaders(200, response.getBytes().length);
        OutputStream os = exchange.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
