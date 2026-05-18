public class HRApp{

    public static void main(String args[])
    {
        System.out.println("HR App starts:");
        Employee emp1=new Employee(101,"harshitha",5000);
        Employee emp2=new Employee(102,"bhavya",6000);
        Department  dept=new Department("Education");
        dept.addEmp(emp1);
        dept.addEmp(emp2);
        dept.addEmp(new Employee(103,"abhi",7000));
        Employee[] employees=dept.getEmployees();
        for(Employee emp:employees)
        {
           System.out.println(emp); 
        }
        System.out.println("Total salary: "+dept.getTotalSalary());
        System.out.println("Avg salary: "+dept.getAvgSalary());
        System.out.println("Emp by id: "+dept.getEmployeeById(100));
    }
}