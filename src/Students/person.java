package Students;

public class person {
    String name;
    int age;

    void displayPersonDetails(){
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}

class student extends  person {
    int studentId;

    void displayStudentDetails() {
        System.out.println("StudentID : " + studentId);
    }
}
class SingleInheritenceDemo{
    public static void main(String[] args) {

        student s = new student();

        s.name = "Jana";
        s.age = 20;
        s.studentId = 101;

        s.displayPersonDetails();
        s.displayStudentDetails();
    }
}
