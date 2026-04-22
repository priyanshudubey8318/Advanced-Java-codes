
import java.util.Arrays;
import java.util.List;

public class Top3HighestEx {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(18,42,7,91,33,25,60);

        list.stream()
            .sorted((a, b) -> b - a)   // lambda for reverse order
            .limit(3)                  // take top 3
            .forEach(n -> System.out.println(n)); // lambda to print

            // .sorted(Comparator.reverseOrder()) // sort descending
            // .limit(3) // take top 3
            // .forEach(System.out::println); // print each
    }
}