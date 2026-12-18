import java.util.Scanner;
public class task3 {
    public static long slow(int a, int n, int m, int[] calls) {
        calls[0]++;
        if (n == 0) {
            return 1 % m;
        }
        return (a * slow(a, n - 1, m, calls)) % m;
    }

    public static long fast(int a, int n, int m, int[] calls) {
        calls[0]++;
        if (n == 0) {
            return 1 % m;
        }
        long x = fast(a, n / 2, m, calls);
        x = (x * x) % m;
        if (n % 2 == 1) {
            x = (x * a) % m;
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int n = sc.nextInt();
        int m = sc.nextInt();
        if (a < 0 || n < 0 || m <= 0) {
            System.out.println("Invalid input");
            return;
        }
        int[] calls1 = {0};
        int[] calls2 = {0};
        System.out.println("Slow: " + slow(a, n, m, calls1));
        System.out.println("Calls: " + calls1[0]);
        System.out.println("Fast: " + fast(a, n, m, calls2));
        System.out.println("Calls: " + calls2[0]);
    }
}