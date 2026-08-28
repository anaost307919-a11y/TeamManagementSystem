import java.util.*;


public
class Praca
        extends Thread {

    private static final Map<Integer, Praca> listPrac = new TreeMap<>();
    private static int liczbaPrac = 1;
    private int id;

    // Supports persisting all jobs to a file.
    private static List<Praca> wszystkiePracy = new ArrayList<>();


    // RodzajPracy enum values: OGOLNA, MONTAZ, DEMONTAZ, WYMIANA.
    private RodzajPracy rodzajPracy;
    // Integer duration, treated as seconds in tests.
    private int czasPracy;
    // Boolean flag indicating whether the job has been completed.
    private boolean czyZrealizowane;
    // Text description of the job.
    private String opis;
    // Collection of prerequisite jobs; if empty, the job can start immediately.
    private List<Praca> zaleznosci;

    // Constructor accepts the job type, duration, description, and an optional set of dependencies.
    public Praca(RodzajPracy rodzajPracy, int czasPracy, String opis, List<Praca> zaleznosci) {
        this.rodzajPracy = rodzajPracy;
        this.czasPracy = czasPracy;
        this.opis = opis;
        this.czyZrealizowane = czyZrealizowane;
        this.id = liczbaPrac++;
        listPrac.put(this.id, this);
// Creates an empty dependency collection when none is provided.
        this.zaleznosci = zaleznosci == null ? new ArrayList<>() : zaleznosci;
        // this refers to the current object instance.
        wszystkiePracy.add(this);

        ZapisDoPliku.zapisDoPliku();
    }

    public static Praca getById(int id) {
        return listPrac.get(id);
    }

    public int getIdPracy() {
        return id;
    }

    public int getCzasPracy() {
        return czasPracy;
    }

    public RodzajPracy getRodzajPracy() {
        return rodzajPracy;
    }

    public boolean isCzyZrealizowane() {
        return czyZrealizowane;
    }

    public String getOpis() {
        return opis;
    }

    public List<Praca> getZaleznosci() {
        return zaleznosci;
    }

    // Prevents null values and duplicate dependencies from being added.
    public void addZaleznosc(Praca praca) {
        if (praca != null && !zaleznosci.contains(praca)) {
            zaleznosci.add(praca);
        }

        ZapisDoPliku.zapisDoPliku();
    }

    // Checks whether all prerequisite jobs have completed.
    // If the job has dependencies, it waits for them to complete before starting its own execution timer.
    public boolean czyMoznaRozpoczac() {
        if (zaleznosci.isEmpty()) {
            return true;
        }

        for (Praca praca : zaleznosci) {
            if (!praca.isCzyZrealizowane()) {
                return false;
            }
        }
        return true;
    }

    public static ArrayList<Praca> getWszystkiePracy() {
        return new ArrayList<>(wszystkiePracy);
    }

    public void run() {
        try {
            // If the job has dependencies, it waits for them to complete before starting its own execution timer.
            while (!czyMoznaRozpoczac()) {
                Thread.sleep(150);
            }

            System.out.println("Rozpoczęto pracę #" + id + ": " + opis);
            // Multiplies the base duration by the RodzajPracy multiplier and converts the result to milliseconds for Thread.sleep().
            // Uses the integer time multiplier so different job types take proportionally longer during run().
            // Simulates job execution by sleeping the thread for the duration defined by RodzajPracy.
            Thread.sleep((long) (czasPracy * rodzajPracy.getMnoznikCzasu() * 1000));
            // Marks the job as completed afterward.
            czyZrealizowane = true;
            // Prints the values of all fields.
            System.out.println("Zakończono pracę #" + id + ": " + opis);
        } catch (InterruptedException e) {
            System.out.println("Przerwano pracę #" + id);
        }

        ZapisDoPliku.zapisDoPliku();
    }

    @Override
    public String toString() {
        return "Praca{" +
                "id=" + id +
                ", rodzajPracy=" + rodzajPracy +
                ", czasPracy=" + czasPracy +
                ", czyZrealizowane=" + czyZrealizowane +
                ", opis='" + opis + '\'' +
        // stream() creates a pipeline over collection elements for operations such as filtering, mapping, and sorting.
             // map(praca -> praca.getIdPracy()) converts each Praca object to its ID, and toList() collects the resulting IDs into a list.
                ", zaleznosci=" + zaleznosci.stream().map(praca -> praca.getIdPracy()).toList() +
                '}';
    }
}