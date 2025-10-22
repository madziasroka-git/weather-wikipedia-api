/**
 *
 *  @author Sroka Magdalena S31283
 *
 */

package zad1;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.stream.Collectors;

public class Service {
    private String city;
    private Double rate1;
    private String currency;

    public Service(String city) throws IOException {
        this.city = city;

    }


    public String getWeather(String city) throws IOException {

        double[] cordinates = getCoordinates(city,this.city);

        double lat = cordinates[0];
        double lon = cordinates[1];

        InputStream inputStream = new URL("https://api.openweathermap.org/data/2.5/weather?lat="+lat+"&lon="+lon+"&appid=489ab878dcb35761fc06323977c9ab8e")
                .openConnection()
                .getInputStream();

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String collect = reader.lines().collect(Collectors.joining());


        return collect;

    }
    public double getRateFor(String currencyCode) throws IOException {



        InputStream inputStream = new URL("https://open.er-api.com/v6/latest/" + currencyCode)
                .openConnection()
                .getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String collect = reader.lines().collect(Collectors.joining());


        JsonObject json = JsonParser.parseString(collect).getAsJsonObject();
        JsonObject rate = json.getAsJsonObject("rates");

        if (rate.has(currencyCode)) {
            this.currency = currencyCode;
            return rate.get(currencyCode).getAsDouble();
        } else
            throw new IOException("Not found currency for that country");

    }

    public double getNBPRate() throws IOException {
        InputStream inputStream = new URL("https://api.nbp.pl/api/exchangerates/rates/A/" + currency  + "?format=json")
                .openConnection()
                .getInputStream();

        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String response = reader.lines().collect(Collectors.joining());

        JsonObject json = JsonParser.parseString(response).getAsJsonObject();
        JsonArray rates = json.getAsJsonArray("rates");

        return rates.get(0).getAsJsonObject().get("mid").getAsDouble();
    }

    public double[] getCoordinates(String city, String country) throws IOException {
        InputStream inputStream = new URL("http://api.openweathermap.org/geo/1.0/direct?q=" + city + "," + country + "&limit=1&appid=489ab878dcb35761fc06323977c9ab8e")
                .openConnection()
                .getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        String collect = reader.lines().collect(Collectors.joining());
        JsonArray json = JsonParser.parseString(collect).getAsJsonArray();

        if (json.size() == 0) {
            throw new IOException("Not found city for that country");
        }
        JsonObject jsonObject = json.get(0).getAsJsonObject();
        double lat = jsonObject.get("lat").getAsDouble();
        double lon = jsonObject.get("lon").getAsDouble();

        return new double[]{lat, lon};

    }





}

