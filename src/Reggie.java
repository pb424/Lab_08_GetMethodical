import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String userSSN = SafeInput.getRegExString(in, "Enter your SSN", "^\\d{3}-\\d{2}-\\d{4}$");
        System.out.println("Your SSN is " + userSSN);

        String mNumber = SafeInput.getRegExString(in, "Enter your M number", "^(M|m)\\d{5}$");
        System.out.println("Your M number is " + mNumber);

        String menuChoice = SafeInput.getRegExString(in, "Enter your choice; Open, Save, View, Quit (O, S, V, Q)", "^[OoSsVvQq]$");
        System.out.println("You chose " + menuChoice);
    }
}
