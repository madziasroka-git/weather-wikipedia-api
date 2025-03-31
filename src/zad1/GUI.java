package zad1;

import com.google.gson.Gson;

import javax.swing.*;
import java.awt.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class GUI {
    private JFrame frame;
    private JTextField cityTextField;
    private JTextField countryTextField;
    private JTextArea resultArea;
    private Service service;
    private String weatherJson;
    private Double rate1;

    public GUI(String weatherJson,Double rate1) {
        frame = new JFrame("Weather and Currency Info");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);


        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2));

        JLabel cityLabel = new JLabel("Enter City:");
        cityTextField = new JTextField();
        JLabel countryLabel = new JLabel("Enter Country:");
        countryTextField = new JTextField();

        JButton submitButton = new JButton("Get Info");

        resultArea = new JTextArea();
        resultArea.setEditable(false);

        panel.add(cityLabel);
        panel.add(cityTextField);
        panel.add(countryLabel);
        panel.add(countryTextField);
        panel.add(submitButton);
        panel.add(new JLabel("Weather Info"));
        panel.add(resultArea);

        frame.add(panel);
        frame.setVisible(true);


        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String city = cityTextField.getText();
                String country = countryTextField.getText();

                try {
                    service = new Service(country);

                    String weatherJson = service.getWeather(city);
                     Weather weather = new Gson().fromJson(weatherJson, Weather.class);
                     resultArea.setText("Weather Data:\n" );
                     resultArea.append("Temperature: " + weather.getTempInCelcious() + "℃");
                     resultArea.append("\nFeels like: " + weather.getFeels_like()+ "℃");
                     resultArea.append("\nPressure: " + weather.getPressure()+ " hPa");

                     Double rateFor = service.getRateFor("USD");
                     resultArea.append("\nCurrency Exchange Rate (USD): " + rateFor);

                    // Get and display NBP rate for PLN
             //       Double nbpRate = service.getNBPRate();
             //       resultArea.append("\nNBP Rate (PLN): " + nbpRate);

                } catch (IOException ex) {
                    resultArea.setText("Error: " + ex.getMessage());
                }


            }
        });
    }
}


