package Recursion;

public class Fibinocci {
    public static void main(String[] args) {
        int n = 5;
        fib(n);
    }

    static void fib(int n) {
        if (n == 0) {
            return;
        }
        int a = 0;
        int b = 1;
        int c;

        System.out.print(a + " " + b + " ");
        for (int i = 2; i < n; i++) {
            c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }

    }
}
