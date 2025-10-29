import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int birthYear = SafeInput.getRangedInt(in, "Enter your birth year", 1950, 2015);
        int birthMonth = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);
        int birthDayLimit = switch (birthMonth) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> 29;
            default -> throw new IllegalStateException("Unexpected value: " + birthMonth);};
        int birthDay = SafeInput.getRangedInt(in, "Enter your birth day",1, birthDayLimit);
        int birthHour = SafeInput.getRangedInt(in, "Enter your birth hour", 1, 24);
        int birthMinute = SafeInput.getRangedInt(in, "Enter your birth minute", 1, 59);
        System.out.println("Your birthdate is " + birthMonth + "/" + birthDay + "/" + birthYear + " " + birthHour + ":" + birthMinute);
    }
}
