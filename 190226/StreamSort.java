import java.util.Arrays;
import java.util.List;

public class StreamSort {
    public static void main(String[] args) {
          List <Integer> list = Arrays.asList(55,22,88,34,99,21);
        System.out.println(list);
        int result =list.stream().sorted((a,b)->b-a).skip(1).findFirst().get();
        System.out.println(result);

    }
}
  