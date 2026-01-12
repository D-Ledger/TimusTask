package TimusTask.Task1639;

import java.util.Scanner;

public class Task1639 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int m = in.nextInt();
        int n = in.nextInt();
        in.close();

        if ((m % 2 == 1) && (n % 2 == 1)) {
            System.out.println("[second]=:]");
        } else {
            System.out.println("[:=[first]");
        }
    }
}
