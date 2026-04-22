import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseSortNames {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ravi", "Anita", "Suresh", "Meena", "Vikas");

        List<String> sortedNamesDesc = names.stream()
                                            .sorted((a, b) -> b.compareTo(a)) // reverse alphabetical
                                            .toList();

        System.out.println("Names in reverse alphabetical order: \n" + sortedNamesDesc);
    }
}