package Bank;

interface BankEx {
    double getInterestRate();
}
class SBI implements BankEx {
    public double getInterestRate() {
        return 6.5;
    }
}
class HDFC implements BankEx {
    public double getInterestRate() {
        return 7.0;
    }
}
class Main{
    public static void main(String[] args) {
        BankEx b1 = new SBI();
        BankEx b2  = new HDFC();

        System.out.println("SBI Interest Rate: " + b1.getInterestRate());
        System.out.println("HDFC Interest rate: " + b2.getInterestRate());
    }
}
