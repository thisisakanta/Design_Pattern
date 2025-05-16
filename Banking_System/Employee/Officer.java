package Employee;

public class Officer extends Employee {
    private String employee_Name=null;

    public Officer(String employee_Name){
        this.employee_Name=employee_Name;
    }
    public String getEmployee_Name()
    {
        return this.employee_Name;
    }
}