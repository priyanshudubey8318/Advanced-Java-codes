record Student(int sid,String name, int rollno) {};
public class RecordMain {
    
    
        public static void main(String[] args) {
        Student s = new Student(1, "Student", 34);
        System.out.println("Student id="+s.sid());
        System.out.println("Student name="+s.name());
        System.out.println("Student roll no="+s.rollno
        ());
    }
}
