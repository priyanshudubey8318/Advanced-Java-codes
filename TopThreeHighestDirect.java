import java.util.*;

public class TopThreeHighestDirect {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(10, 3, 45, 2, 18, 30, 25);

        // Sort directly in descending order and take top 3
        List<Integer> topThree = list.stream()
                                     .sorted((a, b) -> b - a) // descending order
                                     .limit(3)                // take top 3
                                     .toList();

        System.out.println("Top three highest numbers: " + topThree);
    }
}