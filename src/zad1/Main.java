/**
 *
 *  @author Sroka Magdalena S31283
 *
 */

package zad1;


import javax.swing.*;
import java.io.IOException;

public class Main {
  public static void main(String[] args) throws IOException {
    Service s = new Service("Poland");
    String weatherJson = s.getWeather("Warsaw");
     Double rate1 = s.getRateFor("USD");
  //  Double rate2 = s.getNBPRate();
    // ...
    // część uruchamiająca GUI


      SwingUtilities.invokeLater(new Runnable() {
        public void run() {
          new GUI(weatherJson,rate1);
        }
      });
    }

}
