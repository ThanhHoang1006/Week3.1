public class InvalidFundingAmountException extends BankException {
    private final double amount;

    public InvalidFundingAmountException(double amount) {
        super(String.format("Số tiền không hợp lệ: $%.2f", amount));
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}