import java.util.*;
import java.util.stream.Collectors;

public class FilterStrings {
    public static void main(String[] args) {

        // creating a list of names
        List<String> names = Arrays.asList("amit", "ravi", "anil", "vikas", "ashok", "rahul");
        ArrayList<String> list = new ArrayList<String>();
        list.addAll(names);  // ✅ fixed

        // Example: filter names starting with 'a'
        List<String> listA = list.stream()
                                 .filter(s -> s.startsWith("a"))  // ✅ condition
                                 .collect(Collectors.toList());   // ✅ collect results

        System.out.println(listA);
    }
}