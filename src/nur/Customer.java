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
    public int getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    public Account getAccount() {
        return account;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + customerId +
                ", name='" + fullName + '\'' +
                ", phone='" + phone + '\'' +
                ", account=" + account +
                '}';
    }
}
