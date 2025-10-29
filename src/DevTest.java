import java.util.Scanner;

public class DevTest {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String userString = SafeInput.getNonZeroLenString(in, "Enter a string");
        System.out.println(userString);

        int number = SafeInput.getInt(in, "Enter a number");
        System.out.println(number);

        double userDouble = SafeInput.getDouble(in, "Enter a double");
        System.out.println(userDouble);

        int inputNumber = SafeInput.getRangedInt(in, "Enter a number between 1 and 5", 1, 5);
        System.out.println(inputNumber);

        double inputDouble = SafeInput.getRangedDouble(in, "Enter a double between 1 and 5", 1, 5);
        System.out.println(inputDouble);

        boolean yN = SafeInput.getYNConfirm(in, "Enter Y or N");
        System.out.println(yN);

        String regEx = SafeInput.getRegExString(in,"Enter a phone number", "\\d{3}-\\d{3}-\\d{4}");
        System.out.println(regEx);

        SafeInput.prettyHeader("Message Centered Here");
    }
}