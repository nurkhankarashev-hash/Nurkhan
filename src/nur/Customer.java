package nur;

public class Customer {
    private int customerId;
    private String fullName;
    private String phone;
    private Account account;

    public Customer(int customerId, String fullName, String phone, Account account) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.phone = phone;
        this.account = account;
    }

    public void showCustomerInfo() {
        System.out.println("Customer: " + fullName + " (ID: " + customerId + ")");
        System.out.println("Phone: " + phone);
        System.out.println("Account: " + account);
    }

    @Override
    public String toString() {
        return "Customer:" +
                "customerId= " + customerId +
                ", fullName : " + fullName +
                ", phone: " + phone +
                ", account=" + account ;
    }
}
