import java.util.Scanner;
public class task2 {
    public static int maximum(int[] a, int n, int[] calls) {
        calls[0]++;
        if (n == 1) {
            return a[0];
        }
        int max = maximum(a, n - 1, calls);
        if (a[n - 1] > max) {
            return a[n - 1];
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int[] calls = {0};
        System.out.println(maximum(a, n, calls));
        System.out.println("Calls: " + calls[0]);
    }
}