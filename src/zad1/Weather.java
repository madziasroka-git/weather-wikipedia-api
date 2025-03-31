package zad1;

public class Weather {
   WeatherMain main;

   public double getTempInCelcious() {
    return KelvinToCelcious(main.temp);
   }

   public double getFeels_like() {
      return KelvinToCelcious(main.feels_like);
   }

   public double getPressure() {
      return main.pressure;
   }

   public double KelvinToCelcious(double kelvin) {
      double celcious = kelvin - 273.15;
      return Math.round(celcious*100.0)/100.0;
   }
}
