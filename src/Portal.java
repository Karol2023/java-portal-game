import java.util.ArrayList;

public class Portal {

    // Zmienne składowe każdego portalu
    private ArrayList<String> polaPolozenia;
    private String nazwa;

    // Metoda ustawiająca nazwę portalu (wywoływana w przygotujGre)
    public void setNazwa(String nazwaPortalu) {
        nazwa = nazwaPortalu;
    }

    // Metoda ustawiająca pola położenia wylosowane przez pomocnika
    public void setPolaPolozenia(ArrayList<String>pPolozenia){
        polaPolozenia = pPolozenia;
    }
    // Metoda sprawdzająca, czy strzał gracza trafił w ten portal
    public String sprawdz(String ruchGracza) {
        String wynik = "pudło";

        int indeks = polaPolozenia.indexOf(ruchGracza);

        if (indeks >= 0) {
            polaPolozenia.remove(indeks);

            if (polaPolozenia.isEmpty()) {
                wynik = "zatopiony";
                System.out.println("Ups! Zatopiliście portal " + nazwa + " :(");
            } else {
                wynik = "trafiony";
            }
        }
        return wynik;
    }
}
