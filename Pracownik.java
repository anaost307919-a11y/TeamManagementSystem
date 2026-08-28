import java.time.LocalDate;
import java.util.ArrayList;

public
   abstract class Pracownik implements Comparable<Pracownik> {

    // Static list of all created employees.
    private static ArrayList<Pracownik> pracownicy = new ArrayList<>();
    protected String imie;
    protected String nazwisko;
    // LocalDate already implements Comparable.
    protected LocalDate dataUrodzenia;
    protected DzialPracownikow dzialPracownikow;
    protected int id;
    private static int licznikPracownikow = 0;

    // Constructor accepts first name, last name, date of birth, and employee department.
    public Pracownik(String imie, String nazwisko, LocalDate dataUrodzenia, DzialPracownikow dzialPracownikow) {
        this.imie = imie;
        this.dataUrodzenia = dataUrodzenia;
        this.dzialPracownikow = dzialPracownikow;
        this.nazwisko = nazwisko;
        // Unique identifier generated automatically (1, 2, 3, ...).
        this.id = ++licznikPracownikow;
        pracownicy.add(this);

        ZapisDoPliku.zapisDoPliku();
    }

    // compareTo compares employees using multiple fields, such as last name, first name, and date of birth.
    @Override
    public int compareTo(Pracownik other) {
        int wynikNazwisk = this.nazwisko.compareTo(other.nazwisko);
        // A non-zero result indicates the values differ.
        if (wynikNazwisk != 0) {
            return wynikNazwisk;
        }
        int wynikImie = this.imie.compareTo(other.imie);
        if (wynikImie != 0) {
            return wynikImie;
        }
//        int wynikRokUrodzenia = Integer.compare(this.dataUrodzenia.getYear(), other.dataUrodzenia.getYear());
//        if (wynikRokUrodzenia != 0) {
//            return wynikRokUrodzenia;
//        }
//        int wynikMiesioncUrodzenia = Integer.compare(this.dataUrodzenia.getMonthValue(), other.dataUrodzenia.getMonthValue());
//        if (wynikMiesioncUrodzenia != 0) {
//            return wynikMiesioncUrodzenia;
//        }
//        int wynikDzienUrodzenia = Integer.compare(this.dataUrodzenia.getDayOfMonth(), other.dataUrodzenia.getDayOfMonth());
//        if (wynikDzienUrodzenia != 0) {
//            return wynikDzienUrodzenia;
//        }
        int wynikDaty = this.dataUrodzenia.compareTo(other.dataUrodzenia);
        if (wynikDaty != 0) {
            return wynikDaty;
        }
        return 0;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;

        // Persists application state after data operations.
        ZapisDoPliku.zapisDoPliku();
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;

        ZapisDoPliku.zapisDoPliku();
    }

    public DzialPracownikow getDzialPracownikow() {
        return dzialPracownikow;
    }

    public void setDzialPracownikow(DzialPracownikow dzialPracownikow) {
        this.dzialPracownikow = dzialPracownikow;

        ZapisDoPliku.zapisDoPliku();
    }

    public LocalDate getDataUrodzenia() {
        return dataUrodzenia;
    }

    public void setDataUrodzenia(LocalDate dataUrodzenia) {
        this.dataUrodzenia = dataUrodzenia;

        ZapisDoPliku.zapisDoPliku();
    }

    public int getLiczbaPracownikow() {
        return pracownicy.size();
    }

    // Returns the contents of the static employee list.
    public static ArrayList<Pracownik> getWszystkiePracownicy() {
        return new ArrayList<>(pracownicy);
    }

    @Override
    public String toString() {
        return "Pracownik{" +
                "dataUrodzenia=" + dataUrodzenia +
                ", imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", dzialPracownikow=" + dzialPracownikow +
                ", id=" + id +
                '}';
    }
}
