import java.util.Scanner;

public class Eggs {

    // Constants
    public static final double PRICE_PER_DOZEN = 3.25;
    public static final double PRICE_PER_LOOSE_EGG = 0.45;

    // Calculate dozens
    public static int calculateDozens(int eggs) {
        return eggs / 12;
    }

    // Calculate loose eggs
    public static int calculateLooseEggs(int eggs) {
        return eggs % 12;
    }

    // Calculate total cost
    public static double calculateTotalCost(int dozens, int looseEggs) {
        return (dozens * PRICE_PER_DOZEN) +
                (looseEggs * PRICE_PER_LOOSE_EGG);
    }

    // Build explanation
    public static String buildExplanation(int eggs, int dozens,
                                          int looseEggs, double total) {
        return "You ordered " + eggs + " eggs. That's " +
                dozens + " dozen at $" + PRICE_PER_DOZEN +
                " per dozen and " + looseEggs +
                " loose eggs at $" + PRICE_PER_LOOSE_EGG +
                " each for a total of $" +
                String.format("%.2f", total) + ".";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of eggs in the order: ");
        int eggs = input.nextInt();

        // Validate input
        if (eggs < 0) {
            System.out.println("Error: Number of eggs cannot be negative.");
            input.close();
            return;
        }

        // Compute values
        int dozens = calculateDozens(eggs);
        int looseEggs = calculateLooseEggs(eggs);
        double totalCost = calculateTotalCost(dozens, looseEggs);

        // Print explanation
        System.out.println(
                buildExplanation(eggs, dozens, looseEggs, totalCost)
        );

        input.close();
    }
}