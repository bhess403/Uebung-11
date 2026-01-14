package p1;

public class P1_main {
    public static void main(String[] args) {

        System.out.println(potenzIterativ(2.5, 3));
        System.out.println(potenzRekursiv(2.5, 3));
    }

    public static double potenzRekursiv(double a, int b) {
        if (b == 0) {
            return 1.0;
        }

        if (b > 0) {
            return a * potenzRekursiv(a, b - 1);
        }

        return 1.0 / potenzRekursiv(a, b - 1);
    }

    public static double potenzIterativ(double a, int b) {
        if (b == 0) {
            return 1.0;
        }

        boolean negativ = b < 0;
        if (negativ) {
            b = -b;
        }

        double c = 1.0;
        for (int i = 0; i < b; i++) {
            c = c * a;
        }

        return negativ ? 1.0 / c : c;
    }
}
