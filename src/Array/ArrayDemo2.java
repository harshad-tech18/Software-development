package Array;

class Student {
    int sId;
    String sname;
    int age;
    String grade;

    // Constructor
    Student(int sId, String sname, int age, String grade) {
        this.sId = sId;
        this.sname = sname;
        this.age = age;
        this.grade = grade;
    }

    // toString method
    public String toString() {
        return "Student [sId=" + sId + ", sname=" + sname +
               ", age=" + age + ", grade=" + grade + "]";
    }
}

public class ArrayDemo2 {
    public static void main(String[] args) {

        Student s1 = new Student(1, "Rahul", 20, "A");
        System.out.println(s1);

    }
}
