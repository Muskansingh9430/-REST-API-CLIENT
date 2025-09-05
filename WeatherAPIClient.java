import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class WeatherAPIClient {

    // Method to send GET request and fetch API response
    public static String sendGET(String urlString) {
        StringBuilder response = new StringBuilder();
        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            int responseCode = conn.getResponseCode();
            if (responseCode == 200) { // Success
                BufferedReader in = new BufferedReader(
                        new InputStreamReader(conn.getInputStream()));
                String inputLine;
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();
            } else {
                System.out.println("⚠ GET request failed. Response Code: " + responseCode);
            }
        } catch (Exception e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }
        return response.toString();
    }

    public static void main(String[] args) {
        try {
            // Example: Using OpenWeatherMap Free API (Replace with your API key)
            String city = "London";
            String apiKey = "YOUR_API_KEY"; // 🔑 Replace with your OpenWeatherMap API key
            String url = "https://api.openweathermap.org/data/2.5/weather?q="
                        + city + "&appid=" + apiKey + "&units=metric";

            // Step 1: Fetch JSON response
            String jsonResponse = sendGET(url);

            if (!jsonResponse.isEmpty()) {
                // Step 2: Parse JSON response
                JSONObject obj = new JSONObject(jsonResponse);

                String cityName = obj.getString("name");
                JSONObject main = obj.getJSONObject("main");
                double temp = main.getDouble("temp");
                int humidity = main.getInt("humidity");

                JSONObject weather = obj.getJSONArray("weather").getJSONObject(0);
                String description = weather.getString("description");

                // Step 3: Display structured output
                System.out.println("\n🌍 Weather Data for " + cityName + ":");
                System.out.println("------------------------------");
                System.out.println("Temperature: " + temp + " °C");
                System.out.println("Humidity   : " + humidity + " %");
                System.out.println("Condition  : " + description);
            }
        } catch (Exception e) {
            System.out.println("⚠ Exception: " + e.getMessage());
        }
    }
}
