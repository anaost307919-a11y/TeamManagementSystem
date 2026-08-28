import java.time.DayOfWeek;
import java.time.LocalDate;

public
    class Specjalista extends Pracownik
        implements IWykonawca {

    protected String specjalizacja;

    public Specjalista(String imie, String nazwisko, LocalDate dataUrodzenia, DzialPracownikow dzialPracownikow, String specjalizacja) {
        super(imie, nazwisko, dataUrodzenia, dzialPracownikow);
        this.specjalizacja = specjalizacja;

        ZapisDoPliku.zapisDoPliku();
    }

    // Returns the specialist availability status.
    @Override
    public boolean czyDostepny() {
        // Gets the current date.
        LocalDate today = LocalDate.now();
        // Gets the DayOfWeek value.
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        // Gets the numeric weekday value (1 = Monday, 7 = Sunday).
        int dayNumber = dayOfWeek.getValue();
        // Marks the employee as unavailable on the first two days of the week.
        if (dayNumber == 4 ) {
            return false;
        }
        return true;
    }

    @Override
    public String getSpecjalizacja() {
        return this.specjalizacja;
    }

    @Override
    public String toString() {
        return "Specjalista{" +
                "imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", dataUrodzenia=" + dataUrodzenia +
                ", dzial='" + dzialPracownikow.getNazwa() + '\'' +
                ", numerPracownika=" + id +
                ", specjalizacja='" + specjalizacja + '\'' +
                '}';
    }
}