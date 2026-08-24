package medicare;

public class Patient {
    private final int patientId;
    private final String patientName;
    private final int age;
    private final String condition;

    public Patient(int patientId, String patientName, int age, String condition) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.condition = condition;
    }

    public int getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public int getAge() { return age; }
    public String getCondition() { return condition; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %s | Age: %d | Condition: %s",
                patientId, patientName, age, condition);
    }
}
