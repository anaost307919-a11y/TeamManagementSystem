import Exceptions.JobAlreadyFinishedException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public
class Zlecenie
        implements Runnable {
    // TreeMap-based work-order registry indexed by ID.
    public static final Map<Integer, Zlecenie> listZlecen = new TreeMap<>();
    private static final List<Zlecenie> wszystkieZlecenia = new ArrayList<>();
    // Collection of Praca objects.
    private List<Praca> pracy;
    private List<Praca> zaleznosci = new ArrayList<>();


    public static int licznikZlecen = 1;
    private int id;
    // Assigned team.
    private Brygada brygada;
    // The czyPlanowane flag is set only when the object is created.
    public boolean czyPlanowane;
    private StanZlecenia stanZlec;
    // Creation date and time, set in the constructor.
    private LocalDate dataUtworzenia;
    // Start date and time, set after a successful start.
    private LocalDate dataRozpoczencia;
    // Completion date and time, set after all jobs finish.
    private LocalDate dataZakonczenia;

    // Constructor variant with a boolean value.
    public Zlecenie(boolean czyPlanowane) {
        // The czyPlanowane flag is set only when the object is created.
        this.czyPlanowane = czyPlanowane;
        this.pracy = new ArrayList<>();
        this.stanZlec = StanZlecenia.UTWORZONE;
        this.dataUtworzenia = LocalDate.now();
        this.id = licznikZlecen++;

        listZlecen.put(this.id, this);
        wszystkieZlecenia.add(this);

        ZapisDoPliku.zapisDoPliku();
    }

    // Constructor variant with a boolean value and a team.
    public Zlecenie(boolean czyPlanowane, Brygada brygada) {
        // The czyPlanowane flag is set only when the object is created.
        this(czyPlanowane);
        this.brygada = brygada;
        this.stanZlec = StanZlecenia.UTWORZONE;
        this.dataUtworzenia = LocalDate.now();

        ZapisDoPliku.zapisDoPliku();
    }

    // Constructor variant with a boolean value and a job collection.
    public Zlecenie(boolean czyPlanowane, List<Praca> pracy) {
        // The czyPlanowane flag is set only when the object is created.
        this(czyPlanowane);
        this.pracy = pracy;
        this.stanZlec = StanZlecenia.UTWORZONE;
        this.dataUtworzenia = LocalDate.now();

        ZapisDoPliku.zapisDoPliku();
    }

    // Constructor variant with a boolean value, job collection, and team.
    public Zlecenie(boolean czyPlanowane, List<Praca> pracy, Brygada brygada) {
        // The czyPlanowane flag is set only when the object is created.
        this(czyPlanowane);
        this.pracy = pracy;
        // Creates a new list from the existing collection.
        // A direct assignment would make both variables reference the same list.
        this.brygada = brygada;
        this.stanZlec = StanZlecenia.UTWORZONE;
        this.dataUtworzenia = LocalDate.now();

        ZapisDoPliku.zapisDoPliku();
    }

    // Allows additional jobs to be added until the work order is completed.
    public void addPraca(Praca praca) throws JobAlreadyFinishedException {
        if (stanZlec != StanZlecenia.ZAKONCZONE) {
            this.pracy.add(praca);
        } else {
            throw new JobAlreadyFinishedException("Bląd: dodanie nowej pracy nie jest możliwe dla już zakończonego zlecenia.");
        }

        ZapisDoPliku.zapisDoPliku();
    }

    // setBrygade() allows a team to be assigned only once.
    // If no team has been assigned yet (this.brigade == null),
    // assigns it and returns true; otherwise returns false and keeps the existing assignment unchanged.

    // Assigns a team only if none is already assigned; returns success or failure accordingly. Once assigned, the team cannot be changed.
    public boolean setBrygada(Brygada brygada) {
        if (this.brygada == null) {
            this.brygada = brygada;
            ZapisDoPliku.zapisDoPliku();

            // Returns the operation result.
            return true;
        } else {
            System.err.println("Błąd: Brygady raz dodanej nie można zmienić.");
            // Returns the operation result.
            return false;
        }
    }

    public Brygada getBrygada() {
        return brygada;
    }

    public int getId() {
        return id;
    }

    // Uses the is-prefix convention for boolean getters.
    public boolean isCzyPlanowane() {
        return czyPlanowane;
    }

    public StanZlecenia getStanZlec() {
        return stanZlec;
    }

    public List<Praca> getListaPrac() {
        return this.pracy;
    }

    public static Zlecenie getById(int id) {
        return listZlecen.get(id);
    }

    public List<Praca> getZaleznosci() {
        return zaleznosci;
    }

    @Override
    public void run() {
        // A work order cannot start if any team member is
        // unavailable (IWykonawca.czyDostepny() returns false). An appropriate
        // message is displayed and the start is blocked.

        // Checks each employee in the assigned team.
        for (Pracownik pracownik : brygada.getPracownicy()) {
            // Verifies that the employee implements the contractor interface.
            if (pracownik instanceof IWykonawca wykonawca) {
                // Checks availability; work cannot start if the employee is unavailable.
                if (!wykonawca.czyDostepny()) {
                    System.out.println("Pracownik" + pracownik + " nie jest dostemply. Niestety, praca nie moze byc rozpoczenta.");
                    return;
                }
            }
        }
        // Starts processing a newly created work order.
        if (stanZlec == StanZlecenia.UTWORZONE) {
            // Updates the work-order status.
            stanZlec = StanZlecenia.ROZPOCZETE;
            // Records the work-order start time.
            dataRozpoczencia = LocalDate.from(LocalDateTime.now());
            System.out.println(stanZlec.komunikat(id));

            // Starts the jobs.
            for (Praca doPracy : pracy) {
                doPracy.start();
            }
            // Handles a work order that has already been started.
        } else if (stanZlec == StanZlecenia.ROZPOCZETE) {
            boolean zakonczone = true;
            // Checks whether all jobs have completed.
            for (Praca poPracy : pracy) {
                // If at least one job is still incomplete, the work order remains unfinished.
                if (!poPracy.isCzyZrealizowane()) {
                    zakonczone = false;
                    break;
                }
            }
            // Handles the case where all jobs are completed.
            if (zakonczone) {
                // Updates the work-order status.
                stanZlec = StanZlecenia.ZAKONCZONE;
                // Records the completion time.
                dataZakonczenia = LocalDate.from(LocalDateTime.now());
                System.out.println(stanZlec.komunikat(id));
            }
        }

        // Persists application state after job execution.
        ZapisDoPliku.zapisDoPliku();
    }

    @Override
    public String toString() {
        return "Zlecenie{" +
                "brygada=" + brygada +
                ", pracy=" + pracy +
                ", zaleznosci=" + zaleznosci +
                ", id=" + id +
                ", czyPlanowane=" + czyPlanowane +
                ", stanZlec=" + stanZlec +
                ", dataUtworzenia=" + dataUtworzenia +
                ", dataRozpoczencia=" + dataRozpoczencia +
                ", dataZakonczenia=" + dataZakonczenia +
                '}';
    }
}


