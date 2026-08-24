package medicare;

public class Doctor {
    private final int doctorId;
    private final String doctorName;
    private final String speciality;

    public Doctor(int doctorId, String doctorName, String speciality) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.speciality = speciality;
    }

    public int getDoctorId() { return doctorId; }
    public String getDoctorName() { return doctorName; }
    public String getSpeciality() { return speciality; }

    @Override
    public String toString() {
        return String.format("ID: %d | Dr %s | Speciality: %s",
                doctorId, doctorName, speciality);
    }
}
