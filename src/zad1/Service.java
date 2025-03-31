/**
 *
 *  @author Sroka Magdalena S31283
 *
 */

package zad1;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.stream.Collectors;

public class Service {
    private String city;

    public Service(String city) throws IOException {
        this.city = city;
    }


    public String getWeather(String city) throws IOException {
        InputStream inputStream = new URL("https://api.openweathermap.org/data/2.5/weather?q="+ city + "&appid=489ab878dcb35761fc06323977c9ab8e")
                .openConnection()
                .getInputStream();

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String collect = reader.lines().collect(Collectors.joining());


        return collect;

    }
    public double getRateFor(String country) throws IOException {
        InputStream inputStream = new URL("https://open.er-api.com/v6/latest/"+country)
                .openConnection()
                .getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String collect = reader.lines().collect(Collectors.joining());


        JsonObject json = JsonParser.parseString(collect).getAsJsonObject();
        JsonObject rate = json.getAsJsonObject("rates");

        if(rate.has(country)) {
            return rate.get(country).getAsDouble();
        }else
            throw new IOException("Not found currency for that country");

    }
}
