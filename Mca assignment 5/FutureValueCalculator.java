import java.util.Scanner;

public class FutureValueCalculator {

    public static double calculateFutureValue(double principal, double rate, int years) {
        return principal * Math.pow((1 + rate), years);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (in decimal, e.g., 0.05 for 5%): ");
        double rate = sc.nextDouble();

        System.out.print("Enter number of years: ");
        int years = sc.nextInt();

        double futureValue = calculateFutureValue(principal, rate, years);
        System.out.println("Future Value of Investment = " + futureValue);
        sc.close();
    }
}
