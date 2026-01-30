package multilevel;

public class college {
    void name(){
        System.out.println("college is for studying");
    }
}
class staff extends college{
    void work(){
        System.out.println("staff work is teaching");
    }
}
class student extends staff{
    void study(){
        System.out.println("students are always playing");
    }

    public static void main(String[] args) {
        student s = new student();
        s.study();
        s.work();
        s.name();
    }
}
