import java.util.Scanner;
public class task1 {
    public static int digitSum(int n, int b, int[] calls) {
        calls[0]++;
        if (n == 0) {
            return 0;
        }
        return n % b + digitSum(n / b, b, calls);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int b = sc.nextInt();
        if (n < 0 || b < 2) {
            System.out.println("Invalid input");
            return;
        }
        int[] calls = {0};
        System.out.println(digitSum(n, b, calls));
        System.out.println("Calls: " + calls[0]);
    }
}