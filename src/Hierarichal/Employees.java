package Hierarichal;

public class Employees {
    double salary = 50000;
    void cxalculateSalary(){
        System.out.println("salary: " + salary);
    }
}
class manager extends Employees{
    void calculateBonus(){
        double bonus = salary * 0.20;
        System.out.println("Manager Bonus: " + bonus);
    }
}
class Developer extends Employees{
    void calculateIncentive(){
        double incentive = salary * 0.10;
        System.out.println("Developer Incentive: " + incentive);
    }
}
class main{
    public static void main(String[] args) {
        manager m = new manager();
        System.out.println("Manager Details:");
        m.cxalculateSalary();
        m.calculateBonus();

        System.out.println();

        Developer d = new Developer();
        System.out.println("Developer Details:");

        d.cxalculateSalary();
        d.calculateIncentive();
    }
}
