import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            
            if (number > 0) {
                int result = computeDigitalRoot(number);
                System.out.println("Digital Root: " + result);
            } else {
                System.out.println("Error: Please enter a positive integer.");
            }
        } else {
            System.out.println("Error: Invalid input.");
        }
        
        scanner.close();
    }

    public static int computeDigitalRoot(int n) {
        while (n >= 10) {
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            n = sum;
        }
        return n;
    }
}
