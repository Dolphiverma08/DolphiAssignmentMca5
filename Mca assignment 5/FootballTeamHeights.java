import java.util.Random;

public class FootballTeamHeights {

    // Method to find sum of array
    public static int findSum(int[] arr) {
        int sum = 0;
        for (int val : arr) {
            sum += val;
        }
        return sum;
    }

    // Method to find mean of array
    public static double findMean(int[] arr) {
        return (double) findSum(arr) / arr.length;
    }

    // Method to find shortest player
    public static int findShortest(int[] arr) {
        int min = Integer.MAX_VALUE;
        for (int val : arr) {
            if (val < min) {
                min = val;
            }
        }
        return min;
    }

    // Method to find tallest player
    public static int findTallest(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int val : arr) {
            if (val > max) {
                max = val;
            }
        }
        return max;
    }

    // Method to display heights
    public static void displayHeights(int[] arr) {
        System.out.print("Heights of players: ");
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Random rand = new Random();
        int[] heights = new int[11];

        // Generate random heights between 150–250 cm
        for (int i = 0; i < heights.length; i++) {
            heights[i] = 150 + rand.nextInt(101); // 150 to 250
        }

        // Display results
        displayHeights(heights);
        System.out.println("Shortest Height: " + findShortest(heights) + " cm");
        System.out.println("Tallest Height: " + findTallest(heights) + " cm");
        System.out.println("Mean Height: " + String.format("%.2f", findMean(heights)) + " cm");
    }
}
