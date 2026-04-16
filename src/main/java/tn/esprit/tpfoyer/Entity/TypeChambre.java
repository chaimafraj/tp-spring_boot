package tn.esprit.tpfoyer.Entity;

public enum TypeChambre {
    SIMPLE, DOUBLE, TRIPLE;

    public int getCapacite() {
        switch (this) {
            case SIMPLE: return 1;
            case DOUBLE: return 2;
            case TRIPLE: return 3;
            default: return 0;
        }
    }
}