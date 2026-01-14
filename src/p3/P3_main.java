package p3;

public class P3_main {
    public static void main(String[] args) {
        System.out.println(kapitalBerechen(1004, 1));
    }

    public static int kapitalBerechen(double k, int n) {
        if (n == 0) {
            return (int) k;
        }

        double verzinst = k * 1.05;
        int abgerundet = (int) verzinst;

        return kapitalBerechen(abgerundet, n - 1);
    }
}
