import java.util.*;

public class MaxNumberLambda {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 3, 45, 2, 18);

        // Using lambda expression for comparison
        int max = list.stream()
                      .max((a, b) -> a > b ? 1 : (a.equals(b) ? 0 : -1))
                      .get();

        System.out.println("Maximum number: " + max);
    }
}