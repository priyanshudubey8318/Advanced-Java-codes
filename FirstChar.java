import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FirstChar {
    public static void main(String[] args) {
        ArrayList<String> languages = new ArrayList<>(Arrays.asList("java", "python", "c"));

        // Extract first character of each string
        List<Character> firstChar = languages.stream().map(s -> s.charAt(0)).toList();

        System.out.println(firstChar);
    }
}