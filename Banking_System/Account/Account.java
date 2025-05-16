package Account;

public abstract class Account{
    public  abstract String getAccount_Name();
    public abstract float currrent_Balance();
    public abstract void set_current_balance(float balance);
    public abstract void deposit(float depositBalance );
    public  abstract float getLoanBalance();
    public abstract void setLoanBalance(float loanBalance);
    public abstract void withdraw(float withdrawBalance);
    public abstract float getLoanRequestBalance();
    public abstract void setLoanRequestBalance(float loanRequestBalance);
}