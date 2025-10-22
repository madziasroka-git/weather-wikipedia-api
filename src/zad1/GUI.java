package zad1;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.web.WebView;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;



public class GUI {
    private JFrame frame;
    private JTextField cityTextField;
    private JTextField countryTextField;
    private JTextArea resultArea;
    private Service service;
    private String weatherJson;
    private double rate1;
    private JFXPanel jfxPanel;


    public GUI(String weatherJson,double rate1, double rate2) throws IOException {
        frame = new JFrame("Weather and Currency Info");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 600);


        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 20));


        JPanel weatherpanel = new JPanel();
        weatherpanel.setLayout(new BorderLayout());


        panel.add(new JLabel("Weather Info:"));
        panel.add(resultArea);

        frame.add(panel);
        frame.setVisible(true);


        JsonObject weatherJsonObject = JsonParser.parseString(weatherJson).getAsJsonObject();
        String city = weatherJsonObject.get("name").getAsString();


        Weather weather = new Gson().fromJson(weatherJson, Weather.class);
        resultArea.append("Temperature: " + weather.getTempInCelcious() + "℃");
        resultArea.append("\nFeels like: " + weather.getFeels_like()+ "℃");
        resultArea.append("\nPressure: " + weather.getPressure()+ " hPa");

        resultArea.append("\nCurrency Exchange Rate: " + rate1);
        resultArea.append("\nNBP Rate (PLN): " + rate2);

        jfxPanel = new JFXPanel();
        frame.add(jfxPanel,BorderLayout.SOUTH);
        createJFXContent(city);

    }

    public void createJFXContent(String city) throws IOException {
     Platform.runLater(() -> {
         WebView webView = new WebView();
         webView.getEngine().load("https://pl.wikipedia.org/wiki/" + city);
         Scene scene = new Scene(webView);
         jfxPanel.setScene(scene);
     });

    }

}


