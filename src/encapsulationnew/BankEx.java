package encapsulationnew;

public class BankEx {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.setBalance(5000);
        System.out.println("balance is " + b.getBalance());
        b.depodit(2000);
        System.out.println("balance is " + b.getBalance());
        b.withdraw(5000);
        System.out.println("balance is " + b.getBalance());
    }
}
