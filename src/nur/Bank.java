package nur;

public class Bank {
    private String bankName;
    private String address;
    public Bank(String bankName, String address) {
        this.bankName = bankName;
        this.address = address;
    }
    @Override
    public String toString() {
        return "Bank:" +
                "bankName='" + bankName + '\'' +
                ", address:'" + address + '\'' +
                ' ';
    }
}
