// Completed.
import java.time.LocalDate;


public
    class Uzytkownik
        extends Pracownik {

    protected String haslo;
    protected String login;
    protected String inicjaly;

    // Extends Pracownik; the constructor accepts two additional fields: login and password.
    public Uzytkownik(String imie, String nazwisko, LocalDate dataUrodzenia, DzialPracownikow dzialPracownikow, String haslo, String login) {
        super(imie, nazwisko, dataUrodzenia, dzialPracownikow);
        this.haslo = haslo;
        this.login = login;
        // Updates initials automatically when the name is entered or changed.
        // Initials are derived from the first letters of the first and last name and updated automatically after either changes.
        setInicjaly();

        ZapisDoPliku.zapisDoPliku();
    }

    // Instance-level behavior; it applies to a specific class object rather than the class itself.
    public String getInicjaly() {
        return inicjaly;
    }

    private void setInicjaly() {
        // this.inicjaly = this.nazwisko.substring(0,1) + this.imie.substring(0,1);
        // charAt extracts only the first character instead of a substring.
        this.inicjaly = "" + nazwisko.charAt(0) + imie.charAt(0);
    }

    @Override
    public void setImie(String imie) {
        super.setImie(imie);
        // Initials are derived from the first letters of the first and last name and updated automatically after either changes.
        setInicjaly();

        ZapisDoPliku.zapisDoPliku();
    }

    // Sets a new last name and refreshes the initials.
    @Override
    public void setNazwisko(String nazwisko) {
        super.setNazwisko(nazwisko);
        // Initials are derived from the first letters of the first and last name and updated automatically after either changes.
        setInicjaly();

        ZapisDoPliku.zapisDoPliku();
    }

    public String toString() {
        return "Uzytkownik{" +
                "imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", login='" + login + '\'' +
                ", inicjaly='" + inicjaly + '\'' +
                ", dzial='" + dzialPracownikow.getNazwa() + '\'' +
                '}';
    }
}


