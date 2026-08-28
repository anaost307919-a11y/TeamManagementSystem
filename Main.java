import Exceptions.JobAlreadyFinishedException;
import Exceptions.NotUniqueNameException;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Creates departments and employees.

        DzialPracownikow serwis = DzialPracownikow.utworzDzialPracownikow("Serwis");
        DzialPracownikow montaz = DzialPracownikow.utworzDzialPracownikow("Montaz");

        Brygadzista brygadzista_Serwis_Senior = new Brygadzista("Stiven", "Bzu", LocalDate.of(1985, 9, 13), serwis, "SGeBuPe58!", "sBzu");
        Brygadzista brygadzista_Montaz_Middle = new Brygadzista("Helen", "Token", LocalDate.of(1982, 6, 12), montaz, "IleToMa878*34!", "HToken");

        Specjalista specjalista_Serwis_Senior = new Specjalista("Tadeusz", "Growyn", LocalDate.of(1990, 3, 16), serwis, "Elektryk");
        Specjalista specjalista_Serwis_Middle = new Specjalista("Maria", "Luhus", LocalDate.of(1991, 12, 3), montaz, "Mechanik");
        Specjalista specjalista_Montaz_Middle2 = new Specjalista("Valerian", "Wans", LocalDate.of(1993, 9, 18), montaz, "Monter");
        Specjalista specjalista_Montaz_Junior = new Specjalista("Paula", "Bills", LocalDate.of(1994, 5, 12), serwis, "Malarz");

        Uzytkownik uzytkownik = new Uzytkownik("Lena", "Golovach", LocalDate.of(1995, 1, 25), serwis, "TwoiMriiToTwojeZytia1945&", "aHelp");
        Uzytkownik uzytkownik2 = new Uzytkownik("Jasos", "Biba", LocalDate.of(1983, 8, 11), serwis, "JakszczoDuchomTyNePereMoznyjZywyJakNikoly&23!", "JBiba");

        // Assigns specialists to departments.
        serwis.addPacownika(brygadzista_Serwis_Senior);
        serwis.addPacownika(specjalista_Serwis_Senior);
        serwis.addPacownika(specjalista_Serwis_Middle);
        serwis.addPacownika(uzytkownik);

        montaz.addPacownika(brygadzista_Montaz_Middle);
        montaz.addPacownika(specjalista_Montaz_Middle2);
        montaz.addPacownika(specjalista_Montaz_Junior);
        montaz.addPacownika(uzytkownik2);

        // Verifies department-name uniqueness.
        System.out.println("\n ================= DZIALY ======================");
        System.out.println(serwis);
        System.out.println(montaz);

        try {
            DzialPracownikow.utworzDzialPracownikow("Serwis");
        } catch (NotUniqueNameException e) {
            System.out.println(e.getMessage());
        }

        try {
            montaz.setNazwa("Montaz");
        } catch (NotUniqueNameException e) {
            System.out.println(e.getMessage());
        }

        montaz.setNazwa("Montaz i demontaz");
        System.out.println("Nowa nazwa działu: " + montaz.getNazwa());
        // Validates employee and department class methods.

        System.out.println("Liczba pracowników w dziale: " + serwis.getLiczbaPracownikow());
        System.out.println("Lista pracowników działu: " + montaz.getPracownicy());

         serwis.removePracownika(uzytkownik);
              System.out.println("Po usunięciu użytkownika: " + serwis.getLiczbaPracownikow());

          serwis.addPacownika(uzytkownik);

        // Tests automatic initials updates.
        System.out.println("\n================= INICJALY UZYTKOWNIKA ======================");

        System.out.println("Inicjały przed zmianą: " + uzytkownik.getInicjaly());
        uzytkownik.setImie("Jasza");
        uzytkownik.setNazwisko("Lavanow");
        System.out.println("Inicjały po zmianie: " + uzytkownik.getInicjaly());

        System.out.println("\n================= COMPARABLE ====================");

         // String.compareTo() compares character values; for example, Growyn vs. Luhus starts with G (71) and L (76), producing -5.
        int poprawnoscOsoby = specjalista_Serwis_Senior.compareTo(specjalista_Serwis_Middle);
         System.out.println("Wynik compareTo: " + poprawnoscOsoby);

        System.out.println("\n================== INTERFEJS IWYKONAWCA =================");

            IWykonawca wykonawca1 = specjalista_Serwis_Senior;
            IWykonawca wykonawca2 = brygadzista_Serwis_Senior;

        // Checks employee availability.
        System.out.println("Specjalizacja specjalisty: " + wykonawca1.getSpecjalizacja());
        System.out.println("Czy specjalista dostępny: " + wykonawca1.czyDostepny());

        System.out.println("Specjalizacja brygadzisty: " + wykonawca2.getSpecjalizacja());
        System.out.println("Czy brygadzista dostępny: " + wykonawca2.czyDostepny());

        // Displays department members.

        System.out.println("\n================= 7 PRACOWNIKOW =================");

        System.out.println(brygadzista_Serwis_Senior);
        System.out.println(brygadzista_Montaz_Middle);
        System.out.println(specjalista_Serwis_Senior);
        System.out.println(specjalista_Serwis_Middle);
        System.out.println(specjalista_Montaz_Middle2);
        System.out.println(specjalista_Montaz_Junior);
        System.out.println(uzytkownik);
        System.out.println(uzytkownik2);
        System.out.println("Liczba pracownikow Serwis: " + serwis.getLiczbaPracownikow());
        System.out.println("Liczba pracownikow Montaz: " + montaz.getLiczbaPracownikow());

        // Validates team operations.

        System.out.println("\n====================== BRYGADY ====================");

        Brygada brygada_Ogajo = new Brygada("Brygada Serwisowa", brygadzista_Serwis_Senior);
            brygada_Ogajo.addPracownik(specjalista_Serwis_Senior);
            brygada_Ogajo.addPracownik(specjalista_Serwis_Middle);
            brygadzista_Serwis_Senior.addBrygade(brygada_Ogajo);

        System.out.println(brygada_Ogajo);

            List<Pracownik> nowaLista = new ArrayList<>();
            nowaLista.add(specjalista_Montaz_Middle2);
            brygada_Ogajo.addPracownik(nowaLista);

            // Not used in this scenario, but demonstrates how a team can be renamed or added.
        // brygada_Ogajo.setNazwa("brygada_Ochota");
        // Brygada Brygada_Olbrachta = new Brygada("Serwisowa", brygadzista); brygadzista.addBrygade(Brygada_Olbrachta);
        System.out.println(brygada_Ogajo);
        System.out.println("Nazwa brygady: " + brygada_Ogajo.getNazwa());
        System.out.println("Brygadzista brygady: " + brygada_Ogajo.getBrygadzista());
        System.out.println("Pracownicy brygady: " + brygada_Ogajo.getPracownicy());
        System.out.println("Liczba pracowników brygady: " + brygada_Ogajo.getLiczbaPracownikow());

            brygada_Ogajo.setNazwa("\nBrygada Serwisowa");
             System.out.println("Nowa nazwa brygady: " + brygada_Ogajo.getNazwa());
            try {
                brygada_Ogajo.addPracownik(uzytkownik);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

              brygada_Ogajo.deletePracownik(specjalista_Serwis_Middle);
                  System.out.println("Po usunięciu Specjalista Montaz Middle: " + brygada_Ogajo.getPracownicy());

            brygada_Ogajo.addPracownik(specjalista_Serwis_Middle);
            List<Pracownik> doUsuniecia = new ArrayList<>();
            doUsuniecia.add(specjalista_Serwis_Middle);
            brygada_Ogajo.deletePracownik(doUsuniecia);

        brygada_Ogajo.addPracownik(specjalista_Serwis_Middle);

        // Creates a new team and assigns specialists to it.
        Brygada brygada_Wiedzmin = new Brygada("\nBrygada Montazowa", brygadzista_Montaz_Middle);
        brygadzista_Montaz_Middle.addBrygade(brygada_Wiedzmin);
        brygada_Wiedzmin.addPracownik(specjalista_Montaz_Middle2);
        brygada_Wiedzmin.addPracownik(specjalista_Montaz_Junior);

        System.out.println(brygadzista_Montaz_Middle.getBrygady());
        System.out.println(brygada_Wiedzmin);
        System.out.println("Nazwa brygady: " + brygada_Wiedzmin.getNazwa());
        System.out.println("Brygadzista brygady: " + brygada_Wiedzmin.getBrygadzista());
        System.out.println("Pracownicy brygady: " + brygada_Wiedzmin.getPracownicy());
        System.out.println("Liczba pracowników brygady: " + brygada_Wiedzmin.getLiczbaPracownikow());


        Brygada brygada_Hemingweja = new Brygada("\nBrygada Montazowa-Serwisowa", brygadzista_Montaz_Middle);
        brygadzista_Montaz_Middle.addBrygade(brygada_Hemingweja);
        brygada_Hemingweja.addPracownik(specjalista_Montaz_Middle2);
        brygada_Hemingweja.addPracownik(specjalista_Serwis_Middle);

        System.out.println(brygadzista_Montaz_Middle.getBrygady());
        System.out.println(brygada_Hemingweja);
        System.out.println("Nazwa brygady: " + brygada_Hemingweja.getNazwa());
        System.out.println("Brygadzista brygady: " + brygada_Hemingweja.getBrygadzista());
        System.out.println("Pracownicy brygady: " + brygada_Hemingweja.getPracownicy());
        System.out.println("Liczba pracowników brygady: " + brygada_Hemingweja.getLiczbaPracownikow());


        // Creates jobs and validates their execution.

        System.out.println("\n======================= 7 PRAC ===========================");

        Praca roboty_ogolne = new Praca(RodzajPracy.OGOLNA, 2, "Przygotowanie miejsca pracy", new ArrayList<>());
        Praca roboty_demontazowe = new Praca(RodzajPracy.DEMONTAZ, 3, "Demontaz starego elementu", new ArrayList<>(List.of(roboty_ogolne)));
        Praca roboty_montazowe = new Praca(RodzajPracy.MONTAZ, 6, "Montaz nowego elementu", new ArrayList<>(List.of(roboty_demontazowe)));
        Praca roboty_wymianowe = new Praca(RodzajPracy.WYMIANA, 3, "Wymiana uszkodzonej czesci", new ArrayList<>(List.of(roboty_demontazowe)));
        Praca roboty_ogolne_jakosciowe = new Praca(RodzajPracy.OGOLNA, 3, "Kontrola jakosci", new ArrayList<>(List.of(roboty_demontazowe)));
        Praca roboty_ogolne_koncowe = new Praca(RodzajPracy.MONTAZ, 8,"Zakonczenie i porzadkowanie", new ArrayList<>(List.of(roboty_ogolne_jakosciowe)));
        Praca roboty_wymianowe_techmiczne = new Praca(RodzajPracy.WYMIANA, 7, "Odbior techniczny", new ArrayList<>(List.of(roboty_montazowe, roboty_wymianowe, roboty_ogolne_koncowe)));

        System.out.println(roboty_ogolne);
        System.out.println(roboty_demontazowe);
        System.out.println(roboty_montazowe);
        System.out.println(roboty_wymianowe);
        System.out.println(roboty_ogolne_jakosciowe);
        System.out.println(roboty_ogolne_koncowe);
        System.out.println(roboty_wymianowe_techmiczne);

        System.out.println("Zaleznosci Roboty Ogolne: " + roboty_ogolne.getZaleznosci());
        System.out.println("Zaleznosci Roboty Demontazowe: " + roboty_demontazowe.getZaleznosci());
        System.out.println("Zaleznosci Roboty Montazowe: " + roboty_montazowe.getZaleznosci());
        System.out.println("Zaleznosci Roboty Wymianowe: " + roboty_wymianowe.getZaleznosci());
        System.out.println("Zaleznosci Roboty Ogolne Jakosciowe: " + roboty_ogolne_jakosciowe.getZaleznosci());
        System.out.println("Zaleznosci Roboty Ogolne Koncowe: " + roboty_ogolne_koncowe.getZaleznosci());
        System.out.println("Zaleznosci Roboty Wymianowe Techmiczne: " + roboty_wymianowe_techmiczne.getZaleznosci());

        System.out.println("ID Robot Ogólnych: " + roboty_ogolne.getIdPracy());
        System.out.println("Rodzaj Robot Ogólnych: " + roboty_ogolne.getRodzajPracy());
        System.out.println("Czas potrzebny do Robot Ogólnych: " + roboty_ogolne.getCzasPracy());
        System.out.println("Opis Robot Ogólnych: " + roboty_ogolne.getOpis());
        System.out.println("Czy Roboty Ogólne zrealizowana: " + roboty_ogolne.isCzyZrealizowane());
        System.out.println("Czy można rospocząć Roboty Ogólno-Jakościowe: " + roboty_ogolne_jakosciowe.czyMoznaRozpoczac());
        System.out.println("Czy można rospocząć Robot Wymianowe: " + roboty_wymianowe.czyMoznaRozpoczac());

        System.out.println("Praca po ID 5: " + Praca.getById(roboty_ogolne_jakosciowe.getIdPracy()));

        System.out.println("\n================ RODZAJ PRACY ================");

        System.out.println(RodzajPracy.OGOLNA);
        System.out.println("Mnoznik czasu: " + RodzajPracy.OGOLNA.getMnoznikCzasu());

        System.out.println("\n=== ZLECENIE ===");

        List<Praca> prace = new ArrayList<>();
            prace.add(roboty_ogolne);
            prace.add(roboty_montazowe);
            prace.add(roboty_wymianowe);

        // Creates work orders from jobs and validates their behavior.

        Zlecenie zlecenie = new Zlecenie(true, prace, brygada_Ogajo);
        Zlecenie zlecenie2 = new Zlecenie(true, prace, brygada_Wiedzmin);
        Zlecenie zlecenie3 = new Zlecenie(false, prace, brygada_Hemingweja);

        System.out.println("ID zlecenia: " + zlecenie.getId());
        System.out.println("Czy planowane: " + zlecenie.isCzyPlanowane());
        System.out.println("Stan: " + zlecenie.getStanZlec());
        System.out.println("Brygada: " + zlecenie.getBrygada());
        System.out.println("Lista prac: " + zlecenie.getListaPrac());
        System.out.println("Zlecenie po ID: " + Zlecenie.getById(zlecenie.getId()));
        System.out.println("Etykieta stanu: " + zlecenie.getStanZlec().getEtykieta());
        System.out.println("Czy mozna modyfikowac: " + zlecenie.getStanZlec().isMoznaModyfikowac());
        System.out.println("Komunikat: " + zlecenie.getStanZlec().komunikat(zlecenie.getId()));

        System.out.println("ID zlecenia: " + zlecenie2.getId());
        System.out.println("Czy planowane: " + zlecenie2.isCzyPlanowane());
        System.out.println("Stan: " + zlecenie2.getStanZlec());
        System.out.println("Brygada: " + zlecenie2.getBrygada());
        System.out.println("Lista prac: " + zlecenie2.getListaPrac());
        System.out.println("Zlecenie po ID: " + Zlecenie.getById(zlecenie2.getId()));
        System.out.println("Etykieta stanu: " + zlecenie2.getStanZlec().getEtykieta());
        System.out.println("Czy mozna modyfikowac: " + zlecenie2.getStanZlec().isMoznaModyfikowac());
        System.out.println("Komunikat: " + zlecenie2.getStanZlec().komunikat(zlecenie2.getId()));

        System.out.println("ID zlecenia: " + zlecenie3.getId());
        System.out.println("Czy planowane: " + zlecenie3.isCzyPlanowane());
        System.out.println("Stan: " + zlecenie3.getStanZlec());
        System.out.println("Brygada: " + zlecenie3.getBrygada());
        System.out.println("Lista prac: " + zlecenie3.getListaPrac());
        System.out.println("Zlecenie po ID: " + Zlecenie.getById(zlecenie3.getId()));
        System.out.println("Etykieta stanu: " + zlecenie3.getStanZlec().getEtykieta());
        System.out.println("Czy mozna modyfikowac: " + zlecenie3.getStanZlec().isMoznaModyfikowac());
        System.out.println("Komunikat: " + zlecenie3.getStanZlec().komunikat(zlecenie3.getId()));

        System.out.println("\n============== ZLECENIA =================");

      // These Zlecenie instances have null start and end timestamps because they have not yet been started or completed.
        // Validates work-order behavior across multiple teams.
        Zlecenie Ochota = new Zlecenie(true, new ArrayList<>(List.of(roboty_ogolne, roboty_demontazowe, roboty_montazowe, roboty_wymianowe, roboty_ogolne_jakosciowe, roboty_ogolne_koncowe, roboty_wymianowe_techmiczne)), brygada_Ogajo);
            System.out.println("Zlecenie 1 ID: " + Ochota.getId());
            System.out.println("Stan zlecenia: " + Ochota.getStanZlec());
            System.out.println("Prace zlecenia: " + Ochota.getListaPrac());

        Zlecenie Wiedzmin = new Zlecenie(true, new ArrayList<>(List.of(roboty_ogolne, roboty_demontazowe, roboty_montazowe, roboty_wymianowe, roboty_ogolne_jakosciowe, roboty_ogolne_koncowe, roboty_wymianowe_techmiczne)), brygada_Wiedzmin);
            System.out.println("Zlecenie 2 ID: " + Wiedzmin.getId());
            System.out.println("Stan zlecenia: " + Wiedzmin.getStanZlec());
            System.out.println("Prace zlecenia: " + Wiedzmin.getListaPrac());

        Zlecenie Hemingwej = new Zlecenie(true, new ArrayList<>(List.of(roboty_ogolne, roboty_demontazowe, roboty_montazowe, roboty_wymianowe, roboty_ogolne_jakosciowe, roboty_ogolne_koncowe, roboty_wymianowe_techmiczne)), brygada_Wiedzmin);
            System.out.println("Zlecenie 3 ID: " + Hemingwej.getId());
            System.out.println("Stan zlecenia: " + Hemingwej.getStanZlec());
            System.out.println("Prace zlecenia: " + Hemingwej.getListaPrac());


        System.out.println("\n============ GET BY ID ===============");

        System.out.println("Praca ID 1:");
        System.out.println(Praca.getById(roboty_ogolne.getIdPracy()));

        System.out.println("Praca ID 7:");
        System.out.println(Praca.getById(roboty_wymianowe_techmiczne.getIdPracy()));

        System.out.println("Zlecenie ID 1:");
        System.out.println(Zlecenie.getById(Ochota.getId()));

        System.out.println("Zlecenie  ID 2:");
        System.out.println(Zlecenie.getById(Wiedzmin.getId()));

        System.out.println("\n========== START ZLECENIA ===============");

        System.out.println("\n============== CZY PLANOWANE =============");
        System.out.println("Zlecenie 1 planowane: " + Ochota.isCzyPlanowane());

        System.out.println("\n================ KOMUNIKAT STANU ===============");
        System.out.println(Ochota.getStanZlec().komunikat(Ochota.getId()));

        System.out.println("\n=========== TEST NIEZAKONCZONEGO ZLECENIA ==============");
        System.out.println("Stan zlecenia przed startem: " + Ochota.getStanZlec());

            if (Ochota.getStanZlec() != StanZlecenia.ZAKONCZONE) {
                System.out.println("Zlecenie nie jest jeszcze zakonczone");
            } else {
                System.out.println("Zlecenie jest zakonczone");
            }
        brygadzista_Serwis_Senior.addZlecenie(Ochota);
        System.out.println("Niezakonczone zlecenia Brygadzista Serwis Senior: " + brygadzista_Serwis_Senior.getZleceniaNiezakonczone());

            Ochota.run();
                while (Ochota.getStanZlec() != StanZlecenia.ZAKONCZONE) {
                    Ochota.run();
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

        System.out.println("Stan zlecenia 1 po zakonczeniu: " + Ochota.getStanZlec());

        System.out.println("\n============== CZY PLANOWANE =============");
        System.out.println("Zlecenie 4 planowane: " + Ochota.isCzyPlanowane());

        System.out.println("\n=== DANE BRYGADZISTOW ===");
        System.out.println("Brygady Brygadzista Serwis_Senior: " + brygadzista_Serwis_Senior.getBrygady());
        System.out.println("Zlecenia Brygadzista Serwis Senior: " + brygadzista_Serwis_Senior.getZlecenia());

        System.out.println("\n============ TEST DOSTEPNOSCI ==============");
        System.out.println("Czy Specjalista Serwis Senior dostepny: " + specjalista_Serwis_Senior.czyDostepny());
        System.out.println("Czy Brygadzista Serwis Senior dostepny: " + brygadzista_Serwis_Senior.czyDostepny());

         Ochota.run();
             System.out.println("Czy  Specjalista Serwis Senior dostepny po zmianie: " + specjalista_Serwis_Senior.czyDostepny());

        System.out.println("\n=============== TEST PO ZAKONCZENIU ZLECENIA ================");
            if (Ochota.getStanZlec() != StanZlecenia.ZAKONCZONE) {
                System.out.println("Zlecenie nadal nie jest zakonczone");
            } else {
                System.out.println("Zlecenie zostalo zakonczone");
            }
        System.out.println("\n============= USUN UZYTKOWNIKA ================");

            serwis.addPacownika(uzytkownik);
            System.out.println(uzytkownik);

        System.out.println("\n============ BRYGADZISTA PO ZLECENIU ============");

        brygadzista_Serwis_Senior.addZlecenie(zlecenie);
        brygadzista_Serwis_Senior.addZlecenie(Ochota);

        System.out.println(brygadzista_Serwis_Senior.getZleceniaNiezakonczone());

        System.out.println("\nBrygady brygadzisty: " + brygadzista_Serwis_Senior.getBrygady());
        System.out.println("\nZlecenia brygadzysty: " + brygadzista_Serwis_Senior.getZlecenia());
        System.out.println("\nNiezakonczone zlecenia: " + brygadzista_Serwis_Senior.getZleceniaNiezakonczone());

        System.out.println("\n================ TEST DODANIA PRACY PO ZAKONCZENIU =================");
            try {
                Ochota.addPraca(new Praca(RodzajPracy.OGOLNA, 3, "Praca po zakończeniu", new ArrayList<>()));
            } catch (JobAlreadyFinishedException e) {
                System.out.println(e.getMessage());
            }
        System.out.println("\n========= WSZYSCY PRACOWNICY ===========");

            for (Pracownik pracownicy : Pracownik.getWszystkiePracownicy()) {
                System.out.println(pracownicy);
            }

        System.out.println("\n========= WSZYSCY DZIALY ===========");

            for (DzialPracownikow dzialy : DzialPracownikow.getWszystkieDzialy()) {
                System.out.println(dzialy);
            }
        System.out.println("\n================ KONIEC PROGRAMU ===================");

        System.out.println("\n======================= ODCZYT PLIKU ===============================");
            ZapisDoPliku.odczytajZPliku();
    }
}