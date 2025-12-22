package nur;
public class Main {
    public static void main(String[] args) {
        Account acc1 = new Account("ACC001", "Debit", 10000);
        Account acc2 = new Account("ACC002", "Savings", 25000);
        Account acc3 = new Account("ACC003", "Credit", 5000);
        Customer c1 = new Customer(1, "Ali Aliev", "87001234567", acc1);
        Customer c2 = new Customer(2, "Kamit Kaisar", "87007654321", acc2);
        Customer c3 = new Customer(3, "Alizhan Syrym", "87005554433", acc3);
        Bank bank = new Bank("Freedom Bank");
        bank.showCustomer(c1);
        bank.showCustomer(c2);
        bank.showCustomer(c3);
        acc1.deposit(2000);
        acc2.withdraw(5000);
        acc3.deposit(3000);
        System.out.println(acc1);
        System.out.println(acc2);
        System.out.println(acc3);
        bank.compareAccounts(acc1, acc2);
        bank.compareAccounts(acc1, new Account("ACC001", "Debit", 0));
    }
}
