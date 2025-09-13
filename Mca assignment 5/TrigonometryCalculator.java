import java.util.Scanner;

public class TrigonometryCalculator {

    public static double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        double[] result = new double[3];
        result[0] = Math.sin(radians);  // sine
        result[1] = Math.cos(radians);  // cosine
        result[2] = Math.tan(radians);  // tangent
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter angle in degrees: ");
        double angle = sc.nextDouble();

        double[] result = calculateTrigonometricFunctions(angle);
        System.out.println("Sine(" + angle + ") = " + result[0]);
        System.out.println("Cosine(" + angle + ") = " + result[1]);
        System.out.println("Tangent(" + angle + ") = " + result[2]);
    sc.close();
    }
}
