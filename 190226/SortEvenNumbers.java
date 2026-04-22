import java.util.Arrays;
import java.util.List;

public class SortEvenNumbers {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12, 14, 54, 67, 14, 178, 96);

        list.stream()
            .filter(n -> n % 2 == 0)            // keep only even numbers
            .sorted((a, b) -> a - b)            // sort ascending with lambda
            .forEach(n -> System.out.println(n)); // print each
    }
}
