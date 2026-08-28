import java.util.function.Function;

public enum StanZlecenia {

    UTWORZONE("Utworzone", true, (Integer nr) -> {
        // Validates the work-order number.
        if (nr == null || nr <= 0) {
            return "Nieprawidłowy numer";
        } else
            return "Zlecenie #" + nr + " zostało utworzone";
    }),

    ROZPOCZETE("Rozpoczęte", true, (Integer nr) -> {
        if (nr == null || nr <= 0) {
            return "Nieprawidłowy numer";
        } else
            return "Zlecenie #" + nr + " jest realizowane";
    }),

    ZAKONCZONE("Zakończone", false, (Integer nr) -> {
        if (nr == null || nr <= 0) {
            return "Nieprawidłowy numer";
        } else
            return "Zlecenie #" + nr + " zostało zakończone";
    });

    private final String etykieta;
    private boolean moznaModyfikowac;
    // Each status stores a function that accepts a work-order number and generates a text message.
    public final Function<Integer, String> komunikat;

    private StanZlecenia(String etykieta, boolean moznaModyfikowac, Function<Integer, String> komunikat) {
        this.etykieta = etykieta;
        this.moznaModyfikowac = moznaModyfikowac;
        this.komunikat = komunikat;
    }

    public boolean isMoznaModyfikowac() {
        return moznaModyfikowac;
    }

    public String getEtykieta() {
        return etykieta;
    }

    public String komunikat(int id) {
        return komunikat.apply(id);
    }
}