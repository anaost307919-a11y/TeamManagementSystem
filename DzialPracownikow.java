import Exceptions.NotUniqueNameException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public
class DzialPracownikow {

    private String nazwa;
    // A Set maintains a unique collection of department names within this class.
    // Department names must be unique.
    private static Set<String> nazwy = new HashSet<>();
    private Set<Pracownik> pracownicy;
    private static int licznikDzialow = 1;
    private int id;

    // Stores information about all departments and supports persistence after important operations.
    private static List<DzialPracownikow> wszystkieDzialy = new ArrayList<>();


    // Creates objects without requiring direct constructor invocation.
    private DzialPracownikow(String nazwa) {
        this.nazwa = nazwa;
        this.pracownicy = new HashSet<>();
        this.id = licznikDzialow++;

        wszystkieDzialy.add(this);

        ZapisDoPliku.zapisDoPliku();
    }

    // Instances are created exclusively through a static factory method that returns DzialPracownikow or handles an error.
    public static DzialPracownikow utworzDzialPracownikow(String nazwa) throws NotUniqueNameException {
        // Validates name uniqueness.
        // Department names must be unique; a duplicate name triggers NotUniqueNameException.
        if (nazwy.contains(nazwa)) {
            throw new NotUniqueNameException("Błąd: Dział o takiej nazwie już istnieje");
        } else {
            nazwy.add(nazwa);
            return new DzialPracownikow(nazwa);
        }
    }
    // A department can only be renamed to a unique name not already used in the application.

    public void setNazwa(String nowaNazwa) throws NotUniqueNameException {
        // Validates name uniqueness.
        if (nazwy.contains(nowaNazwa)) {
            throw new NotUniqueNameException("Błąd: Dział o takiej nazwie już istnieje");
        }
        nazwy.remove(this.nazwa);
        this.nazwa = nowaNazwa;
        nazwy.add(nazwa);

        // Persists data after each important operation.
        ZapisDoPliku.zapisDoPliku();
    }

    public String getNazwa() {
        return nazwa;
    }

    // Returns the list of employees assigned to the department.
    public Set<Pracownik> getPracownicy() {
        return pracownicy;
    }

    public void addPacownika(Pracownik pracownik) {
        if (pracownik != null) {
            pracownicy.add(pracownik);
        }

        ZapisDoPliku.zapisDoPliku();
    }

    public void removePracownika(Pracownik pracownik) {
        if (pracownik != null) {
            pracownicy.remove(pracownik);
        }

        ZapisDoPliku.zapisDoPliku();
    }

    public int getId() {
        return id;
    }

    public int getLiczbaPracownikow() {
        return pracownicy.size();
    }

    public static ArrayList<DzialPracownikow> getWszystkieDzialy() {
        return new ArrayList<>(wszystkieDzialy);
    }

    @Override
    public String toString() {
        return "DzialPracownikow{" +
                "id=" + id +
                ", nazwa='" + nazwa + '\'' +
                ", pracownicy=" + pracownicy +
                '}';
    }
}
