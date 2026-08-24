package medicare;

import java.util.Scanner;

public class InputHelper {
    private final Scanner keyboard = new Scanner(System.in);

    public int readInt(String message) {
        while (true) {
            System.out.print(message);
            String enteredValue = keyboard.nextLine().trim();
            try {
                return Integer.parseInt(enteredValue);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public String readText(String message) {
        System.out.print(message);
        return keyboard.nextLine().trim();
    }

    public void close() { keyboard.close(); }
}
