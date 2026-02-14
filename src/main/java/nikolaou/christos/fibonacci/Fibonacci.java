package nikolaou.christos.fibonacci;

public class Fibonacci {

    public static void runFibonacci() {
        for(int i = 0; i < 10; i++) {
            System.out.print(fibonacci(i) + " ");
        }

        fibonacciWithLoop(10);
    }

    public static int fibonacci(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (n <= 1) return n;

        return fibonacci(n - 1) + fibonacci(n - 2);

    }

    public static void fibonacciWithLoop(int n) {

        int secondPrevious = 0;
        int firstPrevious = 1;
        System.out.print(secondPrevious + " " + firstPrevious + " ");

        for(int i = 0; i < n; i++) {
            int result = secondPrevious + firstPrevious;
            System.out.print(result + " ");
            secondPrevious = firstPrevious;
            firstPrevious = result;

        }

    }


}
