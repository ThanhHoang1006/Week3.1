public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 5000;
    private static final double MAX_WITHDRAW = 1000;

    /**
     * Thuộc tính của tài khoản tiết kiệm.
     */
    public SavingsAccount(long accountNumber, double balance) {
        super(accountNumber, balance);
    }

    /**
     * Method xử lý hình thức nạp tiền doDepositing.
     */
    @Override
    public void deposit(double amount) {
        double initial = getBalance();
        try {
            doDepositing(amount);
            addTransaction(new Transaction(
                    Transaction.TYPE_DEPOSIT_SAVINGS, amount, initial, getBalance()
            ));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Method xử lý hình thức rút tiền doWithdrawing.
     */
    @Override
    public void withdraw(double amount) {
        double initial = getBalance();
        try {
            if (amount > MAX_WITHDRAW) {
                throw new InvalidFundingAmountException(amount);
            }
            if (getBalance() - amount < MIN_BALANCE) {
                throw new InsufficientFundsException(amount);
            }

            doWithdrawing(amount);
            addTransaction(new Transaction(
                    Transaction.TYPE_WITHDRAW_SAVINGS, amount, initial, getBalance()
            ));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}

