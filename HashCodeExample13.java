import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HashCodeExample13 {
    public static void main(String[] args) {
        List<String> names= Arrays.asList("java","python","javascript");
        ArrayList<String> list = new ArrayList<String>();
        list.addAll(names);
        System.out.println(names);

        List<Integer> hashList=list.stream().map(lang->lang.hashCode()).toList();
        System.out.println(hashList);
    //     list.add("Python");

    //     for (String str : list) {
    //         int hash = str.hashCode();
    //         System.out.println(str + " -> " + hash);
    //     }
    }
}
