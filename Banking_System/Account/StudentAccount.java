package Account;

public class StudentAccount extends Account {
    private String account_name;
    private float currentBalance=0;
    private float loanBalance=0;
    private float loanRequestBalance=0;
    public StudentAccount()
    {
        account_name=null;
    }
    public StudentAccount(String account_name,float init_deposit)
    {
        this.account_name=account_name;
        this.currentBalance=init_deposit;
    }

    @Override
    public String getAccount_Name() {
        return this.account_name;
    }

    @Override
    public float currrent_Balance() {
        return this.currentBalance;
    }

    @Override
    public void set_current_balance(float balance) {
        this.currentBalance=balance;
    }

    @Override
    public void deposit(float depositBalance) {this.currentBalance+=depositBalance;}

    @Override
    public float getLoanBalance() {
        return loanBalance;
    }

    @Override
    public void setLoanBalance(float loanBalance) {this.loanBalance+=loanBalance;}
    public void setLoanRequestBalance(float loanRequestBalance)
    {
        this.loanRequestBalance=loanRequestBalance;
    }
    public float getLoanRequestBalance()
    {
        return loanRequestBalance;
    }
    public void withdraw(float withdrawBalance) {
        if(withdrawBalance<10000)
        {
            if(currentBalance-withdrawBalance>0)
            {
                this.currentBalance=this.currentBalance-withdrawBalance;
                System.out.println("Successful transaction,current balance "+currrent_Balance());
            }
            else
            {
                System.out.println("Invalid transaction,current balance "+currrent_Balance());
            }
        }
        else
        {
            System.out.println("Invalid transaction,current balance "+currrent_Balance());
        }
    }
}
