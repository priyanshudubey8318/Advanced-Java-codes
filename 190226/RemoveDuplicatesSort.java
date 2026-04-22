import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicatesSort {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(12, 14, 54, 67, 14, 178, 96);

        List<Integer> sortedUnique = list.stream()
                                         .distinct()                // remove duplicates
                                         .sorted((a, b) -> a - b)   // sort ascending
                                         .collect(Collectors.toList()); // collect into list

        System.out.println("Sorted unique list: " + sortedUnique);
    }
}