public class CheckingAccount extends Account {
    /**
     * Thuộc tính của tài khoản vãng lai.
     */
    public CheckingAccount(long accountNumber, double balance) {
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
                    Transaction.TYPE_DEPOSIT_CHECKING, amount, initial, getBalance()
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
            doWithdrawing(amount);
            addTransaction(new Transaction(
                    Transaction.TYPE_WITHDRAW_CHECKING, amount, initial, getBalance()
            ));
        } catch (BankException e) {
            System.out.println(e.getMessage());
        }
    }
}
