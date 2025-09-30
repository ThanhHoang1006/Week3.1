import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    public static final String CHECKING = "CHECKING";
    public static final String SAVINGS  = "SAVINGS";

    private final long accountNumber;
    protected double balance;
    protected final List<Transaction> transactionList = new ArrayList<>();

    /**
     * Tạo method lưu các thuộc tính của account.
     */
    protected Account(long accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    /**
     * Trả về số tài khoản của khách hàng.
     */
    public long getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    /**
     *  Kiểm tra tính hợp lệ của giao dịch nạp tiền.
     */
    protected void doDepositing(double amount)
            throws InvalidFundingAmountException {
        if (amount <= 0) {
            throw new InvalidFundingAmountException(amount);
        }
        balance += amount;
    }

    /**
     *  Kiểm tra tính hợp lệ của giao dịch rút tiền.
     */
    protected void doWithdrawing(double amount)
            throws InvalidFundingAmountException, InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidFundingAmountException(amount);
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount);
        }
        balance -= amount;
    }

    /**
     *  Method để lớp con gọi doDepositing/doWithdrawing,bắt ngoại lệ.
     */
    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public void addTransaction(Transaction t) {
        transactionList.add(t);
    }

    /**
     * Trả về lịch sử giao dịch của một tài khoản.
     */
    public String getTransactionHistory() {
        StringBuilder sb = new StringBuilder();
        sb.append("Lịch sử giao dịch của tài khoản ").append(accountNumber).append(":\n");
        for (Transaction t : transactionList) {
            sb.append("- ").append(t.getTransactionSummary()).append("\n");
        }
        return sb.toString().trim();
    }

    /**
     * Loại bỏ tài khoản có cùng số tài khoản.
     */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Account)) {
            return false;
        }
        return ((Account) obj).accountNumber == this.accountNumber;
    }
}
