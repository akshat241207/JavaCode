package challenge78;

public class Customer {
    public static void main(String[] args) {
        BankAccount bank = new BankAccount("001","Akshat Kasera");
        bank.depositeMoney(100);
        System.out.println(bank.withdrawMoney(200));
        bank.depositeMoney(-40);
        bank.withdrawMoney(0);

    }
}


