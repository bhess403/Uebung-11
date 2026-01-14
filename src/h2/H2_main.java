package h2;

public class H2_main {
    static int[] globarray = new int[1000];

    public static void main(String[] args) {
        benchmark(45);
    }

    public static void benchmark(int n) {
        long start = System.nanoTime();
        int result1 = fibonacci(n);
        long end = System.nanoTime();
        System.out.println("fibonacci(" + n + ") = " + result1);
        System.out.println("Elapsed nanoseconds (fibonacci) : " + (end - start));

        start = System.nanoTime();
        int result2 = fibonacciCached(n);
        end = System.nanoTime();
        System.out.println("fibonacciCached(" + n + ") = " + result2);
        System.out.println("Elapsed nanoseconds (fibonacciCached) : " + (end - start));

        start = System.nanoTime();
        int result3 = fibonacciIterativ(n);
        end = System.nanoTime();
        System.out.println("fibonacciIterativ(" + n + ") = " + result3);
        System.out.println("Elapsed nanoseconds (fibonacciIterativ) : " + (end - start));
    }

public static int fibonacci(int n) {
    if (n == 1 || n == 2) return 1;
    if (n == 0) return 0;

    return fibonacci(n - 1) + fibonacci(n - 2);
}

public static int fibonacciCached(int n) {
    if (n == 1 || n == 2) return 1;
    if (n == 0) return 0;

    if (globarray[n] != 0) {
        return globarray[n];
    }

    int result = fibonacciCached(n - 1) + fibonacciCached(n - 2);
    globarray[n] = result;

    return result;
}

public static int fibonacciIterativ(int n) {
    if (n == 0) return 0;
    if (n == 1) return 1;

    int vorletzte = 0;
    int letzte = 1;
    int fibonacci = 0;

    for (int i = 2; i <= n; i++) {
        fibonacci = vorletzte + letzte;
        vorletzte = letzte;
        letzte = fibonacci;
    }

    return fibonacci;
}
}
