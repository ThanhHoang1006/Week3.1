public class Transaction {
    public static final int TYPE_DEPOSIT_CHECKING   = 0;
    public static final int TYPE_WITHDRAW_CHECKING  = 1;
    public static final int TYPE_DEPOSIT_SAVINGS    = 2;
    public static final int TYPE_WITHDRAW_SAVINGS   = 3;

    private final int type;
    private final double amount;
    private final double initialBalance;
    private final double finalBalance;

    /**
     * Phương thức đại diện cho giao dịch.
     */
    public Transaction(int type, double amount, double initialBalance, double finalBalance) {
        this.type = type;
        this.amount = amount;
        this.initialBalance = initialBalance;
        this.finalBalance = finalBalance;
    }

    /**
     * Method nhận vào là kiểu giao dịch định dạng số nguyên, trả về tên kiểu giao dịch.
     */
    public static String getTransactionTypeString(int type) {
        switch (type) {
            case TYPE_DEPOSIT_CHECKING:
                return "Nạp tiền vãng lai";
            case TYPE_WITHDRAW_CHECKING:
                return "Rút tiền vãng lai";
            case TYPE_DEPOSIT_SAVINGS:
                return "Nạp tiền tiết kiệm";
            case TYPE_WITHDRAW_SAVINGS:
                return "Rút tiền tiết kiệm";
            default:
                return "Không xác định";
        }
    }

    /**
     * Method trả về thông tin giao dịch.
     */
    public String getTransactionSummary() {
        return String.format(
                "Kiểu giao dịch: %s. Số dư ban đầu: $%.2f. Số tiền: $%.2f. Số dư cuối: $%.2f.",
                getTransactionTypeString(type), initialBalance, amount, finalBalance);
    }
}
