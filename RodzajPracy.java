public enum RodzajPracy {
    OGOLNA(5),
    MONTAZ(7),
    DEMONTAZ(3),
    WYMIANA(4);

    // Stores an integer time multiplier so different job types take proportionally longer.
    public long mnoznikCzasu;

    RodzajPracy(long mnoznikCzasu) {
        this.mnoznikCzasu = mnoznikCzasu;
    }

    public long getMnoznikCzasu() {
        return  mnoznikCzasu;
    }

    @Override
    public String toString() {
        return switch (this) {
            case OGOLNA -> "Ogólna";
            case MONTAZ -> "Montaż";
            case DEMONTAZ -> "Demontaż";
            case WYMIANA -> "Wymiana";
        };
    }
}
