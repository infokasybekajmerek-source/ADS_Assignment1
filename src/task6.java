import java.util.Scanner;
public class task6 {
    public static void hanoi(int n, char from, char to,
                             char other, int[] calls, int[] moves) {
        calls[0]++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, other, to, calls, moves);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves[0]++;
        hanoi(n - 1, other, to, from, calls, moves);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("Invalid or too large n");
            return;
        }
        int[] calls = {0};
        int[] moves = {0};
        hanoi(n, 'A', 'C', 'B', calls, moves);
        System.out.println("Moves: " + moves[0]);
        System.out.println("Calls: " + calls[0]);
    }
}