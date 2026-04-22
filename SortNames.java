import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortNames {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ravi", "Ankit", "Zoya", "Meena", "kunal");

        List<String> sortedNames = names.stream()
                                        .sorted() // natural order (alphabetical)
                                        .collect(Collectors.toList());

        System.out.println("Sorted names: " + sortedNames);
    }
}
