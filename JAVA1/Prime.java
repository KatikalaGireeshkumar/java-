package JAVA1;

import java.util.Scanner;

/*public class Prime {

    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int j = 2; j <= Math.sqrt(num); j++) {
            if (num % j == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input value
        System.out.print("Enter the ending number (n): ");
        int n = scanner.nextInt();
        
        System.out.println("Prime numbers between 1 and " + n + ":");
        
        // Loop through the range and print prime numbers
        for (int num = 1; num <= n; num++) {
            if (isPrime(num)) {
                System.out.print(num + " ");
            }
        }
    }
}*/


public class Prime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = in.nextInt();

        for (int i = 2; i <= num; i++) {
            int count=0;

            // Only check up to the square root of i for factors
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    count++;
                    break;
                }
            }

            if (count==0) {
                System.out.print(i + " ");
            }
        }

        in.close();
    }
}
