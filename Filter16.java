import java.util.ArrayList;
import java.util.List;

class Student {
    private int sid;
    private String name;
    private int value;

    // Constructor
    public Student(int sid, String name, int value) {
        this.sid = sid;
        this.name = name;
        this.value = value;
    }

    // Getter for value
    public int getValue() {
        return value;
    }

    // For printing
    @Override
    public String toString() {
        return sid + " " + name + " " + value;
    }
}

public class Filter16 {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<Student>();
        list.add(new Student(1, "abc", 60));
        list.add(new Student(2, "xyz", 75));
        list.add(new Student(3, "pqr", 40));
        list.add(new Student(4, "lmn", 85));
        list.add(new Student(5, "def", 55));

        // Filter students with value > 60
        List<Student> g60 = list.stream().filter(s -> s.getValue() > 60).toList();

        System.out.println(g60);
    }
}
