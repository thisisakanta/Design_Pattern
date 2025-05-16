package Bank;
import Account.FixedDepositAccount;
import Account.Account;
import Account.StudentAccount;
import Account.SavingsAccount;
import Employee.ManagingDirector;
import Employee.Officer;
import Employee.Cashier;
import Employee.Employee;


public class Bank{
    private Account[] accounts=new Account[10];
    private Employee[] employees=new Employee[10];
    private Account[] loanRequestAccounts=new Account[10];
    private float internalFund=100000;
    private int accountCount=0;
    private int loanRequestAccountCount=0;

    private int employeeCount=0;
    private float loanInterest=10;
    private float savingsInterestRate =10;
    private float studentInterestRate=5;
    private float fixedDepositInterestRate=15;
    private float depositLimit=50000;

    private float fixedDepositIntialBalance=100000;

    private float loanInterestRate=10;
    private static Bank b=null;
    private int yearCount=0;
    private int withdrawYearLimit=1;
    private Bank(Employee[] employees)
    {
        for(int i=0;i<employees.length;i++) {
            this.employees[employeeCount++] = employees[i];
        }
    }
    public static Bank getInstance(Employee[] employees){
        if(b==null)
        {
            b=new Bank(employees);
        }
        return b;
    }

    public void addAccount(Account a) {accounts[accountCount++]=a;}
    public float getInternalFund() {return internalFund;}

    public void setInternalFund(float internalFund){this.internalFund=internalFund;}

    public float getInterstRate(String accounttype)
    {
        if(accounttype=="Savings")
            return savingsInterestRate;
        else if(accounttype=="FixedDeposit")
            return fixedDepositInterestRate;
        else
            return studentInterestRate;
    }
    public void setInterstRate(String accounttype, float interestrate)
    {
        if(accounttype=="Savings")
            this.savingsInterestRate =interestrate;
        else if(accounttype=="FixedDeposit")
            this.fixedDepositInterestRate=interestrate;
        else
            this.studentInterestRate=interestrate;
    }
    public float getLoanInterest(){return loanInterest;}
    public void updateAccountBalance() {
        this.yearCount++;
        for (Account a : accounts) {
            if (a != null)
            {
                float temp = a.currrent_Balance();
                //System.out.println(temp+a.getLoanBalance());

                float interestbalance = 0;
                if (a instanceof StudentAccount) {
                    interestbalance = temp * studentInterestRate / 100;
                    a.set_current_balance(interestbalance + temp - 500-(a.getLoanBalance()*loanInterest/100));//500 is the cost of maintance of service charge
                } else if (a instanceof SavingsAccount) {
                    interestbalance = temp * savingsInterestRate / 100;
                    a.set_current_balance(interestbalance + temp-(a.getLoanBalance()*loanInterest/100));
                } else {
                    interestbalance = temp * fixedDepositInterestRate / 100;
                    a.set_current_balance(interestbalance + temp-(a.getLoanBalance()*loanInterest/100));
                }
            }
        }
    }
    public void addLoanRequestAccount(Account a,float loanRequestbalance) {
        if(a instanceof StudentAccount&&loanRequestbalance<1000)
        {
            loanRequestAccounts[loanRequestAccountCount++]=a;
            System.out.println("Loan request Successful,sent for approval");
            a.setLoanRequestBalance(loanRequestbalance);
        }
        else if(a instanceof SavingsAccount&&loanRequestbalance<10000)
        {
            loanRequestAccounts[loanRequestAccountCount++]=a;
            System.out.println("Loan request Successful,sent for approval");
            a.setLoanRequestBalance(loanRequestbalance);
        }
        else if(a instanceof FixedDepositAccount&&loanRequestbalance<100000)
        {
            loanRequestAccounts[loanRequestAccountCount++]=a;
            System.out.println("Loan request Successful,sent for approval");
            a.setLoanRequestBalance(loanRequestbalance);
        }
        else
        {
            System.out.println("loan request unsuccessful");
        }

    }
    public void approveLoan()
    {
        for(Account a:loanRequestAccounts)
        {
            if(a!=null) {
                a.set_current_balance(a.getLoanRequestBalance() + a.currrent_Balance());
                a.setLoanBalance(a.getLoanRequestBalance());
                a.setLoanRequestBalance(0);
                System.out.println("Loan for "+a.getAccount_Name()+" approved");

            }
        }
        loanRequestAccountCount=0;
    }
    public int getYearCount() {return yearCount;}
    public Account activeAccount(String s)
    {
        for(Account a:accounts) {
            if (a != null){
                if (a.getAccount_Name().equalsIgnoreCase(s)) {
                    if (a instanceof StudentAccount) {
                        StudentAccount temp = (StudentAccount) a;
                        return temp;
                    } else if (a instanceof SavingsAccount) {
                        SavingsAccount temp = (SavingsAccount) a;
                        return temp;
                    } else {
                        FixedDepositAccount temp = (FixedDepositAccount) a;
                        return temp;
                    }
                }
            }
        }
        return null;
    }

    public Employee activeEmployee(String s) {
        for(Employee a:employees)
        {
            //System.out.println(a.getEmployee_Name());
            if(a!=null) {
                if (a.getEmployee_Name().equalsIgnoreCase(s)) {
                    if (a instanceof ManagingDirector) {
                        ManagingDirector temp = (ManagingDirector) a;
                        return temp;
                    } else if (a instanceof Officer) {
                        Officer temp = (Officer) a;
                        return temp;
                    } else {
                        Cashier temp = (Cashier) a;
                        return temp;
                    }

                }
            }
        }
        return null;
    }
    public int getLoanRequestAccountCount(){return loanRequestAccountCount;}
    public float getIntialBalnceLimit()
    {
        return fixedDepositIntialBalance;
    }
    public float getDepositLimit()
    {
        return depositLimit;
    }
    public int getWithdrawYearLimit()
    {
        return withdrawYearLimit;
    }

}

