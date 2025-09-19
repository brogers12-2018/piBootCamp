import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.IOUtils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.util.Scanner;

public class WeatherAlert {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Please type in your message ");
//        String message = sc.nextLine();
        //44.654464,-110.9592563
        double temp = getTemperature(44.654464, -110.9592563);
        System.out.println(temp);
        String forecast = getWeather(44.654464, -110.9592563, "detailedForecast");
        System.out.println(forecast);
        sendMessage("The temperature is " + temp + ", and the forecast is " + forecast);

    }

    public static String getWeather(double lat, double lng, String property) {
        String url = "https://api.weather.gov/points/" + lat + "," + lng;
        //https://api.weather.gov/points/44.65,-110.96
        ObjectMapper mapper = new ObjectMapper();
        String result = "";
        try {
            JsonNode json = mapper.readTree(new URL(url));
            String forecastURL = json.get("properties").get("forecast").asText();
            JsonNode json2 = mapper.readTree(new URL(forecastURL));
            result = json2.get("properties").get("periods").get(0).get(property).asText();
        }
        //so the above pulls the temperature from lat/lng of a specific area. is there a way to
        //also use selenium after getting an input of a location (within the US) to pull the longitude
        //and latitude, then run the above method to provide a reading?
        catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }

        public static double getTemperature( double lat, double lng){
            String url = "https://api.weather.gov/points/" + lat + "," + lng;
            //https://api.weather.gov/points/44.65,-110.96
            ObjectMapper mapper = new ObjectMapper();
            double temp = 0;
            try {
                JsonNode json = mapper.readTree(new URL(url));
                String forecastURL = json.get("properties").get("forecast").asText();
                JsonNode json2 = mapper.readTree(new URL(forecastURL));
                temp = json2.get("properties").get("periods").get(0).get("temperature").asDouble();
            }
            //so the above pulls the temperature from lat/lng of a specific area. is there a way to
            //also use selenium after getting an input of a location (within the US) to pull the longitude
            //and latitude, then run the above method to provide a reading?
            catch (IOException e) {
                e.printStackTrace();
            }


            return temp;

        }


        public static void sendMessage (String message){
            String url = "https://api.telegram.org/bot8323798983:AAHGrwCB82S0bvOAT46AyufGlp_iMnlATUs/sendMessage?chat_id=8439864973&text=";
            url = url + message;
            try {

                IOUtils.toString(new URL(url));
            } catch (IOException e) {
                e.printStackTrace();

            }
        }
}
