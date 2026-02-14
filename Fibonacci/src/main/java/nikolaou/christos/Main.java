package nikolaou.christos;

public class Main {

    private static Fibonacci fibonacci;


    static void main() {

        fibonacci = new Fibonacci();

        int N = 20;

        fibonacci.withLoop(N);

        for(int i = 0; i < N; i++) {
            System.out.println(fibonacci.withRecursion(i));
        }
    }


}
