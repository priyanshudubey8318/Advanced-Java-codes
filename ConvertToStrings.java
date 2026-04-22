import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ConvertToStrings {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(10, 20, 30));

        // Convert integers to strings without Collectors
        List<String> stringList = numbers.stream()
                                         .map( n -> n.toString()) //or String::valueOf
                                         .toList();   // Java 16+

        System.out.println(stringList);
    }
}