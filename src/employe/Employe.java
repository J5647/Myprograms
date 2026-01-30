package employe;

public class Employe {
    private int empId;
    private String empName;
    private double salary;

    //setter for salary with validation
    public void setSalary(double salary){
        if(salary < 10000){
            System.out.println("Invalid salary.salary must be at least 10000.");
        } else {
            this.salary = salary;
            System.out.println("salary stored successfully.");
        }
    }
    //getter fore salary
    public double getSalary(){
        return salary;
    }

    public static void main(String[] args) {
        Employe emp = new Employe();

        emp.setSalary(15000);

        System.out.println("Employe Salary: "+ emp.getSalary());
    }
}
