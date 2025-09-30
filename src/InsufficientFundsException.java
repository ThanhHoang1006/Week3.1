public class InsufficientFundsException extends BankException {
    private final double amount;

    public InsufficientFundsException(double amount) {
        super(String.format("Số dư tài khoản không đủ $%.2f để thực hiện giao dịch", amount));
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
