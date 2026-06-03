import PomocnikGry.PomocnikGry;

import java.util.ArrayList;

public class PortalGraMax {

    private PomocnikGry pomocnik = new PomocnikGry();

    private ArrayList<Portal> listaPortali = new ArrayList<Portal>();

    private int iloscRuchow = 0;

    //1. Metoda przygotowująca grę
    public void przygotujGre() {

        // TODO: Urworzyć trzy obiekty Portal
        Portal portal1 = new  Portal();
        Portal portal2 = new Portal();
        Portal portal3 = new Portal();

        //TODO: Nadać im nazwy( np. onet.pl, interia.pl, wp.pl)
        portal1.setNazwa("Onet.pl");
        portal2.setNazwa("Wp.pl");
        portal3.setNazwa("Interia.pl");

        //TODO: umieścić je na liście listaPortali
        listaPortali.add(portal1);
        listaPortali.add(portal2);
        listaPortali.add(portal3);

        // Wyświetlenie instrukcji dla gracza (z poprzedniego kroku)
        System.out.println("Witaj w grze Portal!");
        System.out.println("Twój cel to zatopienie trzech portali: Onet.pl, Wp.pl, Interia.pl.");
        System.out.println("Postaraj się zrobić to w jak najmniejszej liczbie ruchów(plansza 7x7.");
        System.out.println("--------------------------------------------------------");

        //TODO: Określić ich położenia na planszy przy pomocy pomocnika


       // Powtórz dla każdego z obiektów Portal zapisanych w tablicy listaPortali
        for (Portal portalDoRozmieszczenia : listaPortali){

            //5. Wywołaj metodę rozmiescPortal() obiektu pomocnika gry, aby pobrać losowe położenie
            // Metoda pomocnika zwraca listę trzech komórek (np.["A3", "A4", "A5"] LUB ["B2", "C2", "D2"])
            ArrayList<String> nowePolozenie = pomocnik.rozmiescPortal1(3);

            //6. Określ położenie każdego z Portali na podstawie wyników zwróconych przez pomocnika
            // Zakładamy, że klasa Portal ma metodę serPolaPolozenia(), która przyjmuje liste współrzędnych
            portalDoRozmieszczenia.setPolaPolozenia(nowePolozenie);
        }// KONIEC POWTÓRZ
    }// KONIEC METODY

    //2.Metoda rozpoczynająca i prowadząca główną pętlę gry
    public void rozpocznijGre() {
        //Pętla działa dopóki lista portali nie jest pusta
        while (!listaPortali.isEmpty()){
            //TODO: Poprosić gracza o podanie ruchu (używając obiektu pomocnik)
            String ruchGracza = pomocnik.pobierzDaneWejsciowe("Podajpole: ");

            //TODO: Wywołać metodę sprawdzRuchGracza() przekazując tam ruch gracza
            sprawdzRuchGracza(ruchGracza);
        }
        //Gdy pętla się skończy(wszystkie portale usunięte), kończymy grę
        zakonczGre();
    }
    //3. Metoda sprawdzająca konkretny ruch gracza
    public void  sprawdzRuchGracza(String ruch) {
        //TODO: zwiększyć licznik iloscRuchów o 1
        //TODO: Przebiec pętlą przez wszystkie portale na liście i wywołać na nich metodę sprawdz()
        //TODO: Jeśli portal zostanie zatopiony, usunąć go z listy

        // 1. INKREMENTUJ liczbę ruchów przechowywanych w składowej iloscRuchow.
        iloscRuchow++; // Zapis "++" zwiększa wartość zmiennej o 1

        // 2. PRZYPISZ zmiennej lokalnej wynik (typu String) wartosc "pudło"
        String wynik = "pudło";

        // 3. POWTÓRZ dla każdego Portalu w tablicy listaPortali.
        // Musimy użyć klasycznej pętli for, ponieważ będziemy usuwać elementy z listy w trakcie jej przeglądania.
        for (int i = 0; i < listaPortali.size(); i++) {
            Portal portalDoSprawdznia = listaPortali.get(i);

            // 4. PRZETWÓRZ pole wskazane przez gracza, wywołując metodę sprawdz() obiektu Portal.
            String wynikTestu = portalDoSprawdznia.sprawdz(ruch);

            // 5. PRZYPISZ zmiennej wartości "trafiony" lub "zatopiony", jeśli to będzie konieczne.
            if (wynikTestu.equals("trafiony")) {
                wynik = "trafiony";
                break;
            }
            if (wynikTestu.equals("zatopiony")) {
                wynik = "zatopiony";

                // 6. JEŚLI wynik ma wartość "zatopiony" TO usun Portal z tablicy listaPortali.
                listaPortali.remove(portalDoSprawdznia);
                break;

            }

        }
        System.out.println(wynik);

    }

    //4. Metoda kończąca grę i podająca wynik
    public void zakonczGre() {
        // 1. WYŚWIETL ogólny komunikat o zakończeniu gry
        System.out.println("----------------------------------------------------");
        System.out.println("Wszystkie portale zostały zatopione! Gra dobiegła końca.");
        System.out.println("Liczba wykonanych ruchów: " + iloscRuchow);

        // 2. JEŚLI liczba ruchów wykonanych przez gracza nie jest duża (np. do 18 strzałów)
        if (iloscRuchow <= 18) {
            System.out.println("Fantastycznie! Gratulacje! Zajeło Ci to naprawdę mało czasu.");
            System.out.println("Twoje biznesowe imperium jest bezpieczne");
        }
        // 3. W PRZECIWNYM RAZIE
        else {
            System.out.println("Serio?! " + iloscRuchow + "ruchów? Ryby w stawie strzelałyby celniej");
            System.out.println("Z taką celnością te portale zdążyłyby zbankrutować same, zanim w nie trafiłeś.");
            System.out.println("Graj dalej, może w końcu odróżnisz współrzędne od losowego klikania.");
        }
    }
    public static void main (String[] args) {
        PortalGraMax gra = new PortalGraMax();
        gra.przygotujGre();
        gra.rozpocznijGre();
    }

}



