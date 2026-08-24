package medicare;

import java.util.ArrayList;
import java.util.List;

public class HospitalSystem {
    private final List<Patient> patientRecords = new ArrayList<>();
    private final List<Doctor> doctorRecords = new ArrayList<>();
    private final BedManager bedManager = new BedManager(10);
    private int nextPatientId = 1001;
    private int nextDoctorId = 501;

    public Patient registerPatient(String patientName, int age, String condition) {
        Patient newPatient = new Patient(nextPatientId++, patientName, age, condition);
        patientRecords.add(newPatient);
        return newPatient;
    }

    public Doctor registerDoctor(String doctorName, String speciality) {
        Doctor newDoctor = new Doctor(nextDoctorId++, doctorName, speciality);
        doctorRecords.add(newDoctor);
        return newDoctor;
    }

    public Patient findPatient(int patientId) {
        for (Patient patientRecord : patientRecords) {
            if (patientRecord.getPatientId() == patientId) return patientRecord;
        }
        return null;
    }

    public void admitPatient(int patientId) {
        Patient patientRecord = findPatient(patientId);
        if (patientRecord == null) {
            System.out.println("Patient not found.");
            return;
        }
        if (bedManager.assignBed(patientId)) {
            System.out.println("Patient " + patientId + " admitted successfully.");
        } else {
            System.out.println("No beds are currently available.");
        }
    }

    public void dischargePatient(int bedNumber) {
        if (bedManager.releaseBed(bedNumber)) {
            System.out.println("Patient discharged and bed released.");
        } else {
            System.out.println("Bed is invalid or already available.");
        }
    }

    public void displayPatients() {
        System.out.println("\n--- PATIENTS ---");
        if (patientRecords.isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        for (Patient patientRecord : patientRecords) {
            System.out.println(patientRecord);
        }
    }

    public void displayDoctors() {
        System.out.println("\n--- DOCTORS ---");
        if (doctorRecords.isEmpty()) {
            System.out.println("No doctors registered.");
            return;
        }
        for (Doctor doctorRecord : doctorRecords) {
            System.out.println(doctorRecord);
        }
    }

    public BedManager getBedManager() { return bedManager; }
}
