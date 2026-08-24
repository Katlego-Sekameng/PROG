package medicare;

public class Main {
    public static void main(String[] args) {
        HospitalSystem medicareSystem = new HospitalSystem();
        InputHelper input = new InputHelper();

        medicareSystem.registerDoctor("Thabo Mokoena", "General Medicine");
        medicareSystem.registerDoctor("Lerato Dlamini", "Paediatrics");

        boolean running = true;

        System.out.println("=================================");
        System.out.println("       MEDICARE HOSPITAL SYSTEM");
        System.out.println("=================================");

        while (running) {
            System.out.println("\n1. Register patient");
            System.out.println("2. View patients");
            System.out.println("3. View doctors");
            System.out.println("4. Admit patient");
            System.out.println("5. View beds");
            System.out.println("6. Discharge patient");
            System.out.println("7. Exit");

            int choice = input.readInt("Select an option: ");

            switch (choice) {
                case 1 -> {
                    String patientName = input.readText("Patient name: ");
                    int patientAge = input.readInt("Patient age: ");
                    String patientCondition = input.readText("Medical condition: ");
                    Patient createdPatient = medicareSystem.registerPatient(
                            patientName, patientAge, patientCondition);
                    System.out.println("Registered successfully. Patient ID: "
                            + createdPatient.getPatientId());
                }
                case 2 -> medicareSystem.displayPatients();
                case 3 -> medicareSystem.displayDoctors();
                case 4 -> {
                    int patientId = input.readInt("Enter patient ID: ");
                    medicareSystem.admitPatient(patientId);
                }
                case 5 -> medicareSystem.getBedManager().displayBeds();
                case 6 -> {
                    int bedNumber = input.readInt("Enter bed number: ");
                    medicareSystem.dischargePatient(bedNumber);
                }
                case 7 -> {
                    running = false;
                    System.out.println("Thank you for using the Medicare Hospital System.");
                }
                default -> System.out.println("Invalid option. Please select 1-7.");
            }
        }

        input.close();
    }
}
