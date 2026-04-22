
import java.util.Arrays;
import java.util.List;
public class Uppercase {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("sachin", "rahul", "amit");

        // Using map() to convert to uppercase
        List<String> upperNames = names.stream().map(String::toUpperCase).toList();

        System.out.println(upperNames);
    }
}