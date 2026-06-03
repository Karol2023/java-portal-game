# Gra Portale (Battle-Sink Game) 🚢🌐

Klasyczna gra tekstowa inspirowana grą w statki, zrealizowana na podstawie założeń z książki *"Java. Rusz głową!"* (Head First Java).

## 📝 O Projekcie
Gra polega na zatopieniu trzech wirtualnych portali internetowych (`Onet.pl`, `Wp.pl`, `Interia.pl`) rozmieszczonych losowo przez algorytm na planszy o wymiarach 7x7. Każdy portal zajmuje 3 sąsiadujące ze sobą komórki. Celem gracza jest zniszczenie wszystkich celów w jak najmniejszej liczbie ruchów.

### Czego nauczyłem się podczas tego projektu?
* **Programowania obiektowego (OOP):** Podział odpowiedzialności pomiędzy niezależne klasy (`PortalGraMax`, `Portal`, `PomocnikGry`).
* **Zarządzania kolekcjami:** Wykorzystanie `ArrayList` do dynamicznego przechowywania obiektów oraz kontrolowania współrzędnych celów.
* **Praktycznego debugowania:** Radzenie sobie z błędami czasu wykonania, w tym dogłębne zrozumienie mechaniki powstawania błędu `NullPointerException` przy przekazywaniu referencji obiektów.

## 🚀 Jak uruchomić grę
1. Sklonuj repozytorium na swój komputer.
2. Otwórz projekt w IDE (np. IntelliJ IDEA).
3. Uruchom klasę `PortalGraMax` (zawierającą metodę `main`).
4. Wpisuj współrzędne w konsoli (np. `A3`, `B5`, `G0`).

## 🎮 Przykład rozgrywki
```text
Witaj w grze Portal!
Twój cel to zatopienie trzech portali: Onet.pl, Wp.pl, Interia.pl.
Postaraj się zrobić to w jak najmniejszej liczbie ruchów (plansza 7x7).
--------------------------------------------------------
Podaj pole: A2
pudło

Podaj pole: B3
trafiony