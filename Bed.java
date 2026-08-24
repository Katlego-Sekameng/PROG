package medicare;

public class Bed {
    private final int bedNumber;
    private boolean occupied;
    private int patientId;

    public Bed(int bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patientId = -1;
    }

    public int getBedNumber() { return bedNumber; }
    public boolean isOccupied() { return occupied; }
    public int getPatientId() { return patientId; }

    public boolean assignTo(int newPatientId) {
        if (occupied) return false;
        occupied = true;
        patientId = newPatientId;
        return true;
    }

    public boolean release() {
        if (!occupied) return false;
        occupied = false;
        patientId = -1;
        return true;
    }

    @Override
    public String toString() {
        return occupied
                ? "Bed " + bedNumber + " - Occupied by patient " + patientId
                : "Bed " + bedNumber + " - Available";
    }
}
