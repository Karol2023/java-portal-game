package PomocnikGry;

import javax.imageio.IIOException;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Locale;

public class PomocnikGry {

    private static final String alfabet = "abcdefg";
    private int dlugoscPlanszy = 7;
    private int wielkoscPlanszy = 49;
    private int[] plansza = new int[wielkoscPlanszy];
    private int iloscPortali = 0;

    public String pobierzDaneWejsciowe(String komunikat) {
        String daneWejsciowe = null;
        System.out.print(komunikat + " ");
        try {
            BufferedReader is = new BufferedReader(
                    new InputStreamReader(System.in));
            daneWejsciowe = is.readLine();
            if (daneWejsciowe.length() == 0) return null;
        } catch (IIOException e) {
            System.out.println("IOException: " + e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return daneWejsciowe.toLowerCase(Locale.ROOT);
    }

    public ArrayList rozmiescPortal1(int wielkoscPortalu) {
        ArrayList<String> zajetePola = new ArrayList<String>();
        String[] wspolrzedneLnc = new String[wielkoscPortalu];
        String pomoc = null;
        int[] wspolrzedne = new int[wielkoscPortalu];
        int prob = 0;
        boolean powodzenie = false;
        int polozenie = 0;

        iloscPortali++;

        int inkr = 1;
        if ((iloscPortali % 2) == 1) {
            inkr = dlugoscPlanszy;
        }
        while (!powodzenie & prob++ < 200) {
            polozenie = (int) (Math.random() * wielkoscPlanszy);
            //System.out.print(" sprawdź " + polozenie);
            int x = 0;
            powodzenie = true;
            while (powodzenie && x < wielkoscPortalu) {
                if (plansza[polozenie] == 0) {
                    wspolrzedne[x++] = polozenie;
                    polozenie += inkr;
                    if (polozenie >= wielkoscPlanszy) {
                        powodzenie = false;
                    }
                    if (x > 0 & (polozenie % dlugoscPlanszy == 0)) {
                        powodzenie = false;
                    }
                } else {
                    //System.out.print(" juz zajęte " + location);
                    powodzenie = false;
                }
            }
        }
        int x = 0;
        int wiersz = 0;
        int kolumna = 0;
        //System.out.println("\n");
        while (x < wielkoscPortalu) {
            plansza[wspolrzedne[x]] = 1;
            wiersz = (int) (wspolrzedne[x] / dlugoscPlanszy);
            kolumna = wspolrzedne[x] % dlugoscPlanszy;
            pomoc = String.valueOf(alfabet.charAt(kolumna));
            zajetePola.add(pomoc.concat((Integer.toString(wiersz))));
            x++;
            //System.out.println(" współrzędne "+x+" = "+zajetePola);

        }
        //System.out.println("\n");
        return zajetePola;

    }




}
