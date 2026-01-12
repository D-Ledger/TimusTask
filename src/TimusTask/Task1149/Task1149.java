package TimusTask.Task1149;

import java.util.Scanner;

public class Task1149 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        String[] A = new String[n + 1];

        for (int i = 1; i <= n; i++) {
            StringBuilder Ai = new StringBuilder();
            for (int j = 1; j <= i; j++) {
                if (j == 1) {
                    Ai.append("sin(").append(j);
                } else {
                    if (j % 2 == 0) {
                        Ai.append("-sin(").append(j);
                    } else {
                        Ai.append("+sin(").append(j);
                    }
                }
            }
            for (int j = 0; j < i; j++) {
                Ai.append(")");
            }
            A[i] = Ai.toString();
        }

        StringBuilder Sn = new StringBuilder();

        for (int i = 1; i < n; i++) {
            Sn.append("(");
        }

        for (int i = 1; i <= n; i++) {
            Sn.append(A[i]);
            if (i < n) {
                Sn.append("+").append(n - i + 1).append(")");
            }
        }
        Sn.append("+1");

        System.out.println(Sn);
    }
}
