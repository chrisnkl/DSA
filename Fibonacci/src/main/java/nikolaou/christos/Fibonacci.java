package nikolaou.christos;

public class Fibonacci {

    public void withLoop(int N) {

        int firstNumber = 0;
        int secondNumber = 1;

        System.out.println(firstNumber);
        System.out.println(secondNumber);

        for(int i = 0; i < N; i++) {

            int fibonacci = firstNumber + secondNumber;
            System.out.println(fibonacci);

            firstNumber = secondNumber;
            secondNumber = fibonacci;

        }
    }

    public int withRecursion(int N) {

        if(N <= 1) return N;

        return withRecursion(N - 1) + withRecursion(N - 2);
    }

}
