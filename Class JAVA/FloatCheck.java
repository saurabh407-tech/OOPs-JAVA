// 1) Write a program to take two floating point number and check wheather the number are same upto three decimal places if
//   a) if they are same then find the prime factor
//   b) if they are not same then find the next prime number
// 2) Write a program to take a number from a user and divide it into three equal parts 
//    a) If the divided parts perform as an AP print their factorial
//    b) If the perform as an GP then then find their factorial
// 3) Write a program to perform all trignometric function 

import java.util.Scanner;

public class FloatCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first float number: ");
        float num1 = sc.nextFloat();

        System.out.print("Enter second float number: ");
        float num2 = sc.nextFloat();

        int n1 = (int)(num1 * 1000);
        int n2 = (int)(num2 * 1000);

        if (n1 == n2) {
            System.out.println("Both numbers are same up to 3 decimal places.");
            int n = (int)num1;
            System.out.print("Prime factors of " + n + ": ");
            for (int i = 2; i <= n; i++) {
                while (n % i == 0) {
                    System.out.print(i + " ");
                    n = n / i;
                }
            }
            System.out.println();
        } else {
            System.out.println("Numbers are not same up to 3 decimal places.");
            int max = (int)(num1 > num2 ? num1 : num2);
            int next = max + 1;
            boolean found = false;

            while (!found) {
                int count = 0;
                for (int i = 2; i <= next / 2; i++) {
                    if (next % i == 0) {
                        count++;
                        break;
                    }
                }
                if (count == 0) {
                    found = true;
                } else {
                    next++;
                }
            }

            System.out.println("Next prime number after max of both: " + next);
        }
    }
}
