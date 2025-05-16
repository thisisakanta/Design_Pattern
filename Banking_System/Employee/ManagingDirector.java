package Employee;

public class ManagingDirector extends Employee {
    private String employee_Name=null;
    public ManagingDirector(String employee_Name){
        this.employee_Name=employee_Name;
    }

    public String getEmployee_Name()
    {
        return this.employee_Name;
    }
}