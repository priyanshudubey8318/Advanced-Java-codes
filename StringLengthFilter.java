  import java.util.*;

public class StringLengthFilter {
    public static void main(String[] args) {

        // creating list of strings
        List<String> list = Arrays.asList("java", "python", "c", "react", "c#", "nextjs", "nodejs");

        System.out.println("Strings with length greater than 4 are:");

        // using stream and filter
        list.stream().filter(s -> s.length() > 4).forEach(s -> System.out.println(s));
    }
}
