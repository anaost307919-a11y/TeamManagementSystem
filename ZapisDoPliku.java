import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

class ZapisDoPliku {
    private  static String filename = "Project_1_stan.txt";
    public static void zapisDoPliku() {

        try (PrintWriter zapisz = new PrintWriter(new FileWriter(filename))) {

            zapisz.println("==============Dział Pracowników==============");
            for (DzialPracownikow dzial : DzialPracownikow.getWszystkieDzialy()) {
                zapisz.println(dzial);
            }
            zapisz.println("=============Pracownicy===============");
            for (Pracownik pracownicy : Pracownik.getWszystkiePracownicy()) {
                zapisz.println(pracownicy);
            }
            zapisz.println("===============Zlecenia===============");
            for (Zlecenie zlecenia : Zlecenie.listZlecen.values()) {
                zapisz.println(zlecenia);
            }
            zapisz.println("===================== Pracy ==========================");
            for (Praca pracy : Praca.getWszystkiePracy()) {
                zapisz.println(pracy);
            }
            zapisz.println("==================== Brygady ======================");
            for (Brygada brygady : Brygada.getWszystkieBrygady()) {
                zapisz.println(brygady);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void odczytajZPliku() {
        try {
            java.io.BufferedReader odczytaj = new java.io.BufferedReader(new java.io.FileReader(filename));

            String line;

            while ((line = odczytaj.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}