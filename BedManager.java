package medicare;

import java.util.ArrayList;
import java.util.List;

public class BedManager {
    private final List<Bed> hospitalBeds = new ArrayList<>();

    public BedManager(int numberOfBeds) {
        for (int bedIndex = 1; bedIndex <= numberOfBeds; bedIndex++) {
            hospitalBeds.add(new Bed(bedIndex));
        }
    }

    public Bed findAvailableBed() {
        for (Bed hospitalBed : hospitalBeds) {
            if (!hospitalBed.isOccupied()) return hospitalBed;
        }
        return null;
    }

    public boolean assignBed(int patientId) {
        Bed availableBed = findAvailableBed();
        return availableBed != null && availableBed.assignTo(patientId);
    }

    public boolean releaseBed(int bedNumber) {
        Bed selectedBed = findBed(bedNumber);
        return selectedBed != null && selectedBed.release();
    }

    public Bed findBed(int bedNumber) {
        for (Bed hospitalBed : hospitalBeds) {
            if (hospitalBed.getBedNumber() == bedNumber) return hospitalBed;
        }
        return null;
    }

    public void displayBeds() {
        System.out.println("\n--- BED STATUS ---");
        for (Bed hospitalBed : hospitalBeds) {
            System.out.println(hospitalBed);
        }
    }
}
