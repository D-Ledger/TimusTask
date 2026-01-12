package TimusTask.Task1225;

import java.util.Scanner;

public class Task1225 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        in.close();

        if (n == 1) {
            System.out.println(2);
            return;
        }

        long[] fib = new long[n + 1];
        fib[1] = 1;
        fib[2] = 1;
        for (int i = 3; i <= n; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        long result = 2 * fib[n];
        System.out.println(result);
    }
}
