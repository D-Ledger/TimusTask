package TimusTask.Task1001;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task1001 {
    public static void main(String[] args) {
        List<Long> numbers = new ArrayList<>();

        try (Scanner in = new Scanner(System.in)) {
            while (in.hasNext()) {
                if (in.hasNextLong()) {
                    numbers.add(in.nextLong());
                } else {
                    in.next();
                }
            }
        }

        for (int i = numbers.size() - 1; i >= 0; i--) {
            long number = numbers.get(i);
            double sqrt = Math.sqrt(number);
            System.out.printf("%.4f\n", sqrt);
        }
    }
}
