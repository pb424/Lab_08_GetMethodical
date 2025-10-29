public class CtoFTableDisplay {
    public static void main(String[] args) {
        System.out.println("Celsius |\tFahrenheit");
        for (int i = -100; i <= 100; i++)
        {
            System.out.printf("%4d°\t|\t%.2f°\n",i,CtoF(i));
        }
    }
    public static double CtoF(double Celsius) {
        return (Celsius * 9 / 5) + 32;
    }
}
