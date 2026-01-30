package Polymorphsim;

class RuntimeDemo {
    public static void main(String[] args) {
        Employee[] employees = new Employee[3];

        employees[0] = new Employee();
        employees[1] = new Employee();
        employees[2] = new Employee();

        for (Employee emp : employees){
            emp.work();  // Runtime Ploymorphism
        }
    }
}
