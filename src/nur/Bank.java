package nur;
public class Bank {
    private String bankName;

    public Bank(String bankName) {
        this.bankName = bankName;
    }

    public void showCustomer(Customer customer) {
        System.out.println(customer);
    }

    public void compareAccounts(Account a1, Account a2) {
        if (a1.equals(a2)) {
            System.out.println("Accounts are the SAME");
        } else {
            System.out.println("Accounts are DIFFERENT");
        }
    }
}

