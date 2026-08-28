import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


public
class Brygadzista
        extends Uzytkownik
        implements IWykonawca {

    // List of teams assigned to this foreman.
    private Set<Brygada> brygady;
    // List of all work orders handled by the assigned teams.
    private Set<Zlecenie> zlecenia = new HashSet<>();

    public Brygadzista(String imie, String nazwisko, LocalDate dataUrodzenia, DzialPracownikow dzialPracownikow, String haslo, String login) {
        super(imie, nazwisko, dataUrodzenia, dzialPracownikow, haslo, login);
        this.brygady = new HashSet<>();

        ZapisDoPliku.zapisDoPliku();
    }

    @Override
    public String getSpecjalizacja() {

        return "Brygadzista";
    }

    // List of teams assigned to this foreman.
    public Set<Brygada> getBrygady() {
        return brygady;
    }

    // Returns all work orders handled by the assigned teams.
    public Set<Zlecenie> getZlecenia() {
        //   Set<Zlecenie> zlecenia = new HashSet<>();
        //     for(Brygada brygada : brygady) {
        //         zlecenia.addAll(brygada.getZlecenie());
        //     }
        return zlecenia;
    }

    public void addBrygade(Brygada brygada) {
        this.brygady.add(brygada);

        ZapisDoPliku.zapisDoPliku();
    }

    // Returns the foreman availability status.
    @Override
    public boolean czyDostepny() {
        // Gets the current date.
        LocalDate today = LocalDate.now();
        // Gets the DayOfWeek value.
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        // Gets the numeric weekday value (1 = Monday, 7 = Sunday).
        int dayNumber = dayOfWeek.getValue();
        // Marks the employee as unavailable on the first two days of the week.
        if (dayNumber == 3 || 2 == dayNumber) {
            return false;
        }
        return true;
    }

    // Unfinished work orders.
    public Set<Zlecenie> getZleceniaNiezakonczone() {
        Set<Zlecenie> zlecenieNiezakoczone = new HashSet<>();
        // Creates a list of work orders whose status is not "ZAKONCZONE".
        for (Zlecenie zlecenieP : zlecenia) {
            if (zlecenieP.getStanZlec() != StanZlecenia.ZAKONCZONE) {
                zlecenieNiezakoczone.add(zlecenieP);
            }
        }
        return zlecenieNiezakoczone;
    }

    public void addZlecenie(Zlecenie zlecen) {
        if (zlecen != null) {
            zlecenia.add(zlecen);
            ZapisDoPliku.zapisDoPliku();
        }

        ZapisDoPliku.zapisDoPliku();
    }

    @Override
    public String toString() {
        return "Brygadzista{" +
                "imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", login='" + login + '\'' +
                ", inicjaly='" + inicjaly + '\'' +
                ", dzial='" + dzialPracownikow.getNazwa() + '\'' +
                '}';
    }
}