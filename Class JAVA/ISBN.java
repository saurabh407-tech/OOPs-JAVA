import java.util.Random;

public class ISBN {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] digits = new int[10];
        System.out.print("Generated ISBN: ");
        for (int i = 0; i < 10; i++) {
            digits[i] = rand.nextInt(10);
            System.out.print(digits[i]);
        }

        int sum = 0;
        for (int i = 0; i < 10; i++) {
            sum += digits[i] * (10 - i);
        }

        if (sum % 11 == 0) {
            System.out.println("\nIt is a valid ISBN-10.");
        } else {
            System.out.println("\nIt is NOT a valid ISBN-10.");
        }
    }
}
