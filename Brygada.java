import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public
    class Brygada {

    private final int id;
    private String nazwa;
    private Brygadzista brygadzista;
    private Set<Pracownik> pracownicy;
    private static int iloscBrygad = 1;
    // Required for persisting application state.
    private static List<Brygada> wszystkieBrygady = new ArrayList<>();
    private List<Brygada> brygady = new ArrayList<>();


    public Brygada(String nazwa, Brygadzista brygadzista) {
        this.nazwa = nazwa;
        this.id = iloscBrygad++;
        this.brygadzista = brygadzista;
        this.pracownicy = new HashSet<>();
        this.pracownicy.add(brygadzista); // Adds the foreman to the team members.
        wszystkieBrygady.add(this);

        ZapisDoPliku.zapisDoPliku();
    }

    // Adds an employee to the team while preventing a plain Uzytkownik instance from being added.
    // instanceof checks whether an object belongs to a specific class or one of its subclasses.

    // Supports adding either one employee or a list of employees through method overloading.
    public void addPracownik(Pracownik pracownik) throws IllegalArgumentException {
        // A direct Uzytkownik instance cannot be added; Specjalista and Brygadzista instances are allowed.
        if (pracownik instanceof Uzytkownik && !(pracownik instanceof Brygadzista)) {
            // Throws an exception when attempting to add a direct Uzytkownik instance.
            throw new IllegalArgumentException("Nie można dodać Uzytkownika do brygady");
        }
        pracownicy.add(pracownik);

        ZapisDoPliku.zapisDoPliku();
    }

    // Supports adding either one employee or a list of employees through method overloading.
    public void addPracownik(List<Pracownik> pracownicy) {
        for (Pracownik pracownicyP : pracownicy) {
            addPracownik(pracownicyP);
        }

        ZapisDoPliku.zapisDoPliku();
    }

    public Set<Pracownik> getPracownicy() {
        return pracownicy;
    }

    public String getNazwa() {
        return nazwa;
    }

    public Brygadzista getBrygadzista() {
        return brygadzista;
    }

    public void setBrygadzista(Brygadzista brygadzista) {
        this.brygadzista = brygadzista;

        ZapisDoPliku.zapisDoPliku();
    }

    public void setNazwa(String nazwa) {
        this.nazwa = nazwa;

        ZapisDoPliku.zapisDoPliku();
    }

    public int getId() {
        return id;
    }

    // Allows an employee to be removed from the team.
    public void deletePracownik(Pracownik pracownik) {
        if (pracownik != brygadzista) {
            pracownicy.remove(pracownik);
        }

        ZapisDoPliku.zapisDoPliku();
    }

    // Removes employees from the collection.
    public void deletePracownik(List<Pracownik> pracownicy) {
        for (Pracownik pracownik : pracownicy) {
            deletePracownik(pracownik);
        }

        ZapisDoPliku.zapisDoPliku();
    }

    // No setter is exposed for Set<Pracownik> pracownicy, preventing external replacement of the employee collection.
    public int getLiczbaPracownikow() {
        return pracownicy.size();
    }

//    public Set<Zlecenie> getZlecenie() {
//        Set<Zlecenie> lZlecen = new HashSet<>();
//
//        for (Zlecenie zlecenie : Zlecenie.listZlecen.values()) {
//            if (brygady.contains(zlecenie.getBrygada())) {
//                lZlecen.add(zlecenie);
//            }
//        }
//        return lZlecen;
//    }

    public static ArrayList<Brygada> getWszystkieBrygady() {
        return new ArrayList<>(wszystkieBrygady);
    }

    @Override
    public String toString() {
        return "Brygada{" +
                "brygadzista=" + brygadzista +
                ", id=" + id +
                ", nazwa='" + nazwa + '\'' +
                ", pracownicy=" + pracownicy +
                '}';
    }
}

