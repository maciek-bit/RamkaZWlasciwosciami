import javax.swing.*;
import java.awt.*;

public class RamkaZWlasciwosciami {
    public static void main(String[] args) {
        JFrame ramka = new JFrame();
        // Ustawienie tytułu
        ramka.setTitle("Aplikacja z ustawionymi właściwościami");
        // Ustawienie minimalnej wielkości okna (wymaga importu java.awt.Dimension)
        ramka.setMinimumSize(new Dimension(500, 200));
        // Ustawienie koloru tła (dla Content Pane)
        ramka.getContentPane().setBackground(Color.LIGHT_GRAY);
        // definiuję kolor tła
        Color kolorTla = new Color(80,150,200);
        // stosuję zdefiniowany kolor tła
        ramka.getContentPane().setBackground(kolorTla);
        // Zakaz zmiany rozmiaru przez użytkownika
        ramka.setResizable(false);
        // Ustawienie położenia okna na środku ekranu
        ramka.setLocationRelativeTo(null);
        // Ustawienie operacji zamykania
        ramka.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Wymuszenie ustalenia ostatecznego rozmiaru (jeśli nie użyto setSize)
        ramka.pack();
        // Ustawienie widoczności
        ramka.setVisible(true);
    }
}
