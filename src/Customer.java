import java.util.ArrayList;
import java.util.List;

public class Customer {
    private long idNumber;
    private String fullName;
    private final List<Account> accountList = new ArrayList<>();

    /**
     * Customer không có thuộc tính.
     */
    public Customer() {}

    /**
     * Customer có thuộc tính idNumber và fullName.
     */
    public Customer(long idNumber, String fullName) {
        this.idNumber = idNumber;
        this.fullName = fullName;
    }

    /**
     * Method trả về cố CMND, thiết lập số CMND.
     */
    public long getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(long idNumber) {
        this.idNumber = idNumber;
    }

    /**
     * Method trả về tên khách hàng, thiết lập tên khách hàng.
     */
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Method thêm account.
     */
    public void addAccount(Account account) {
        if (account != null) {
            accountList.add(account);
        }
    }

    /**
     * Method xóa account.
     */
    public void removeAccount(Account account) {
        accountList.remove(account);
    }

    /**
     * Trả về danh sách account của khách hàng.
     */
    public List<Account> getAccountList() {
        return accountList;
    }

    /**
     * In ra thông tin khách hàng.
     */
    public String getCustomerInfo() {
        return String.format("Số CMND: %d. Họ tên: %s.", idNumber, fullName);
    }
}
