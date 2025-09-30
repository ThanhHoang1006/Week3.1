import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Bank {
    private java.util.List<Customer> customerList = new java.util.ArrayList<Customer>();

    public List<Customer> getCustomerList() {
        return customerList;
    }

    /**
     * Method đọc danh sách khách hàng.
     */
    public void readCustomerList(InputStream inputStream) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(inputStream))) {
            String line;
            Customer current = null;

            Pattern customerPattern = Pattern.compile("^(.+?)\\s+(\\d{9})\\s*$");
            Pattern accountPattern = Pattern.compile(
                    "^(" + "\\d{10})\\s+(CHECKING|SAVINGS)\\s+([+-]?\\d+(?:\\.\\d+)?)\\s*$",
                    Pattern.CASE_INSENSITIVE);

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                Matcher mc = customerPattern.matcher(line);
                Matcher ma = accountPattern.matcher(line);

                if (mc.matches()) {
                    String name = mc.group(1).trim();
                    long id = Long.parseLong(mc.group(2));
                    current = new Customer(id, name);
                    customerList.add(current);
                } else if (ma.matches() && current != null) {
                    long accNo = Long.parseLong(ma.group(1));
                    String type = ma.group(2).toUpperCase(Locale.ROOT);
                    double bal = Double.parseDouble(ma.group(3));

                    Account acc = type.equals(Account.CHECKING)
                            ? new CheckingAccount(accNo, bal)
                            : new SavingsAccount(accNo, bal);
                    current.addAccount(acc);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method trả về dữ liệu danh sách khách hàng sắp xếp tăng dần theo số CMND.
     */
    public String getCustomersInfoByIdOrder() {
        List<Customer> cp = new ArrayList<>(customerList);
        cp.sort(Comparator.comparingLong(Customer::getIdNumber));
        StringBuilder sb = new StringBuilder();
        for (Customer c : cp) {
            sb.append(c.getCustomerInfo()).append("\n");
        }
        return sb.toString().trim();
    }

    /**
     * Method trả về dữ liệu danh sách khách hàng sắp xếp tăng dần theo tên khách hàng.
     */
    public String getCustomersInfoByNameOrder() {
        List<Customer> cp = new ArrayList<>(customerList);
        cp.sort(Comparator.comparing(Customer::getFullName, String.CASE_INSENSITIVE_ORDER));
        StringBuilder sb = new StringBuilder();
        for (Customer c : cp) {
            sb.append(c.getCustomerInfo()).append("\n");
        }
        return sb.toString().trim();
    }
}
