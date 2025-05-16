package Employee;

public class Cashier extends Employee {
    private String employee_Name=null;

    public Cashier(String employee_Name){
        this.employee_Name=employee_Name;
    }
    public String getEmployee_Name()
    {
        return this.employee_Name;
    }
}