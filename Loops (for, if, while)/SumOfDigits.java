import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        int sum = 0;
        int remaining = number;

        while (remaining > 0) {
            sum += remaining % 10;
            remaining /= 10;
        }

        System.out.println("Sum of digits: " + sum);
        scanner.close();
    }
}
