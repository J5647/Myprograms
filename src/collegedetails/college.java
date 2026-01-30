package collegedetails;

public class college {
    String collegeName = "PSG Enginearing college";

    void showCollege(){
        System.out.println("College Name :" + collegeName);
    }
}

class Department extends college {
    String departnameName = "Computer Science";
    void showDepartment(){
        System.out.println("Department Name: " + departnameName);
    }
}

class Student extends Department{
    String studentName = "Jana";
     void showStudent(){
         System.out.println("Student Name: " + studentName);
     }

public static void main(String[] args) {
    Student s = new Student();

    s.showCollege(); // from College
    s.showDepartment(); // from Department
    s.showStudent(); // from Student
}
}
