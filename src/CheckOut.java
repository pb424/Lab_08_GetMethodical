import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        double totalPrice = 0;
        boolean moreItems;
        do {
            double itemPrice = SafeInput.getRangedDouble(in, "Enter the price of the item (0.50 to 10.00)", 0.5, 10);
            totalPrice += itemPrice;
            moreItems = SafeInput.getYNConfirm(in, "Do you have more items? (Y/N)");
        } while (moreItems);
        System.out.printf("The total price is $%.2f", totalPrice);
    }
}
