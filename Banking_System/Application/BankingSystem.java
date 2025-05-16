package Application;

import java.util.Scanner;
import Account.FixedDepositAccount;
import Account.Account;
import Account.StudentAccount;
import Account.SavingsAccount;
import Employee.ManagingDirector;
import Employee.Officer;
import Employee.Cashier;
import Employee.Employee;
import Bank.Bank;

public class BankingSystem {
    public static void main(String [] args)
    {
        Account openAccount=null;
        Employee openEmployee=null;
        Scanner scanner=new Scanner(System.in);
        Employee[] employees = new Employee[8];
        int employeeCount=0;
        employees[employeeCount++]=new ManagingDirector("MD");
        employees[employeeCount++]=new Officer("S1");
        employees[employeeCount++]=new Officer("S2");

        for(int i=1;i<=5;i++)
        {
            employees[employeeCount++]=new Cashier("C"+i);
        }

        Bank b= Bank.getInstance(employees);

        while(true)
        {
            String userInput=scanner.nextLine();
            String[] part = userInput.split(" ");
            if(part[0].equalsIgnoreCase("create"))
            {
                if(b.activeAccount(part[1])!=null)
                {
                    System.out.println("There is one account with the same name");
                }
                else {

                    float init_deposit = Float.parseFloat(part[3]);
                    if (part[2].equalsIgnoreCase("Fixed Deposit")) {
                        if (init_deposit < b.getIntialBalnceLimit()) {
                            System.out.println("cannot create account as the amount is low");
                        } else {
                            openAccount = new FixedDepositAccount(part[1], init_deposit);
                            b.addAccount(openAccount);
                            System.out.println("Fixed account for "+openAccount.getAccount_Name()+" created "+"initial balance"+openAccount.currrent_Balance());
                        }

                    } else if (part[2].equalsIgnoreCase("Student")) {
                        openAccount = new StudentAccount(part[1], init_deposit);
                        b.addAccount(openAccount);
                        System.out.println("Student account for "+openAccount.getAccount_Name()+" created "+"initial balance"+openAccount.currrent_Balance());
                    } else {
                        openAccount = new SavingsAccount(part[1], init_deposit);
                        b.addAccount(openAccount);
                        System.out.println("Savings account for "+openAccount.getAccount_Name()+" created "+"initial balance"+openAccount.currrent_Balance());
                    }

                }
            }
            else if(part[0].equalsIgnoreCase("deposit"))
            {
                float depositamount=Float.parseFloat(part[1]);
                if(openAccount instanceof FixedDepositAccount)
                {
                    if(depositamount<b.getDepositLimit())
                    {
                        System.out.println("not possible");
                    }
                    else{
                        openAccount.deposit(depositamount);
                        System.out.println(depositamount+" deposited;"+"current balance "+openAccount.currrent_Balance());
                    }
                }
                else
                {
                    openAccount.deposit(depositamount);
                    System.out.println(depositamount+" deposited;"+"current balance "+openAccount.currrent_Balance());

                }
            }
            else if(part[0].equalsIgnoreCase("withdraw"))
            {
                if(openAccount instanceof FixedDepositAccount)
                {
                    if(b.getYearCount()>b.getWithdrawYearLimit()) {
                         openAccount.withdraw(Float.parseFloat(part[1]));
                        System.out.println("Successful transaction,current balance "+openAccount.currrent_Balance());
                     }
                    else
                    {
                        System.out.println("Invalid transaction,current balance "+openAccount.currrent_Balance());
                    }
                }
                else
                {
                    openAccount.withdraw(Float.parseFloat(part[1]));
                }

            }

            else if(part[0].equalsIgnoreCase("close"))
            {
               if(openEmployee!=null) {
                   System.out.println("operations is closed for "+openEmployee.getEmployee_Name());

               }
                else if(openAccount!=null) {
                    System.out.println("Transaction is closed for "+openAccount.getAccount_Name());
                }
                openAccount=null;
                openEmployee=null;
            }
            else if(part[0].equalsIgnoreCase("open"))
            {
                int getLoanaccountNumber=b.getLoanRequestAccountCount();

                if(b.activeAccount(part[1]) instanceof StudentAccount)
                {
                    openAccount=(StudentAccount)b.activeAccount(part[1]);
                    System.out.println("Welcome Back "+openAccount.getAccount_Name());
                }
                else if(b.activeAccount(part[1]) instanceof SavingsAccount)
                {

                    openAccount=(SavingsAccount)b.activeAccount(part[1]);
                    System.out.println("Welcome Back "+openAccount.getAccount_Name());
                }
                else if(b.activeAccount(part[1]) instanceof FixedDepositAccount)
                {

                    openAccount=(FixedDepositAccount)b.activeAccount(part[1]);
                    System.out.println("Welcome Back "+openAccount.getAccount_Name());

                }
                else if(b.activeEmployee(part[1]) instanceof ManagingDirector)
                {
                    openEmployee=(ManagingDirector) b.activeEmployee(part[1]);
                    if(getLoanaccountNumber>0)
                    {
                    System.out.println(openEmployee.getEmployee_Name()+" is active"+",loan request is pending");}
                    else
                    {
                        System.out.println(openEmployee.getEmployee_Name()+" is active");
                    }
                }
                else if(b.activeEmployee(part[1]) instanceof Officer)
                {
                    openEmployee=(Officer) b.activeEmployee(part[1]);
                    if(getLoanaccountNumber>0)
                    {
                        System.out.println(openEmployee.getEmployee_Name()+" is active"+",loan request is pending");}
                    else
                    {
                        System.out.println(openEmployee.getEmployee_Name()+" is active");
                    }
                }
                else
                {
                    openEmployee=(Cashier) b.activeEmployee(part[1]);
                    if(getLoanaccountNumber>0)
                    {
                        System.out.println(openEmployee.getEmployee_Name()+" is active"+",loan request is pending");}
                    else
                    {
                        System.out.println(openEmployee.getEmployee_Name()+" is active");
                    }
                }
            }
            else if(part[0].equalsIgnoreCase("Approve"))
            {
                if(openEmployee instanceof ManagingDirector || openEmployee instanceof Officer)
                {
                    b.approveLoan();

                }
            }
            else if(part[0].equalsIgnoreCase("request"))
            {

                b.addLoanRequestAccount(openAccount,Float.parseFloat(part[1]));

            }
            else if(part[0].equalsIgnoreCase("see"))
            {
                if(openEmployee instanceof ManagingDirector)
                {
                    System.out.println("Internal fund is "+b.getInternalFund());
                }
                else
                {
                    System.out.println("you dont have permission for this");
                }
            }
            else if(part[0].equalsIgnoreCase("change"))
            {
                if(openEmployee instanceof ManagingDirector)
                {
                    b.setInterstRate(part[1],Float.parseFloat(part[2]));
                    System.out.println(part[1]+" account interest rate is changed");
                }
                else
                {
                    System.out.println("YOU DONT HAVE PERMISSION FOR THIS KIND OF OPERATION");
                }

            }
            else if(part[0].equalsIgnoreCase("query"))
            {
                System.out.println(" your current balace: "+openAccount.currrent_Balance()+",loan balance:"+openAccount.getLoanBalance());
            }
            else if(part[0].equalsIgnoreCase("lookup"))
            {
                System.out.println(part[1]+" Current Balance is "+b.activeAccount(part[1]).currrent_Balance());
            }
            else if(part[0].equalsIgnoreCase("INC"))
            {
                b.updateAccountBalance();
                System.out.println(b.getYearCount()+" year passed");
            }

        }


    }
}
