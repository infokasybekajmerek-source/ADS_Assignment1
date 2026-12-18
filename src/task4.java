import java.util.Scanner;
public class task4 {
    public static long G(int n, int p, int q, int[] calls) {
        calls[0]++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return G(n - 1, p, q, calls) + G(n - 2, p, q, calls);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int q = sc.nextInt();
        int n = sc.nextInt();
        if (n < 0 || n > 35) {
            System.out.println("Invalid or too large n");
            return;
        }
        int[] calls = {0};
        System.out.println(G(n, p, q, calls));
        System.out.println("Calls: " + calls[0]);
    }
}