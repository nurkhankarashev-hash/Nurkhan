package nur;
public class Main {
    public static void main(String[] args){
        Bank bank = new Bank("Freedom Bank", "Astana");
        Account acc1 = new Account("KZ001", "Savings", 100000);
        Account acc2 = new Account("KZ002", "Checking", 50000);
        Account acc3 = new Account("KZ003","Checking",100000);
        Customer c1 = new Customer(1, "Bakhtyar Zaynutdinov", "87771112233", acc1);
        Customer c2 = new Customer(2, "Maxim Samorodov", "87014445566", acc2);
        Customer c3 = new Customer(3,"Galymzhan Kenzhebek","87477770101",acc3);
        System.out.println(bank);
        System.out.println(c1);
        System.out.println(c2);
        System.out.println(c3);
        System.out.println("acc1 equals acc2? " + acc1.equals(acc2));
        System.out.println("acc1 equals acc3? " + acc1.equals(acc3));
    }
}
