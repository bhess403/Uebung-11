package p2;

public class P2_main {
    public static void main(String[] args) {

        System.out.println(logZweiIterativ(32));
        System.out.println(logZweiRekursiv(32));
    }

    public static int logZweiRekursiv(int a) {

        if (a % 2 != 0 || a == 0) {
            return 0;
        }

        return 1 + logZweiRekursiv(a / 2);
    }

    public static int logZweiIterativ(int a) {
        int b = 0;

        while (a % 2 == 0 && a != 0) {
            b++;
            a = a / 2;
        }

        return b;
    }
}
