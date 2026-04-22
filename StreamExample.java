import java.util.Arrays;
import java.util.List;

public class StreamExample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 20, 30, 30);

        numbers.stream()
               .distinct()                // removes duplicates
               .filter(n -> n > 15)       // keeps only numbers greater than 15
               .forEach(System.out::println); // prints each result
    }
}