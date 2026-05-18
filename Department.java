public class Department {
    private String name;
    private Employee[] emps=new Employee[10];

    public Department(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name=name;
    }

    private int lastempindex=-1;
    //adds employee to department
    public void addEmp(Employee anEmployee)
    {
        if(lastempindex<emps.length-1)
        {
            lastempindex++;
            emps[lastempindex]=anEmployee;
        } 
    }

    public Employee[] getEmployees()
    {
        Employee[] actualEmployees=new Employee[lastempindex+1];
        for(int i=0;i<actualEmployees.length;i++)
        {
            actualEmployees[i]=emps[i];
        }
        return actualEmployees;
    }
    
    //get employee count
    public int getEmployeeCount()
    {
        return lastempindex+1;
    }

    //get employee by id
   public Employee getEmployeeById(int empid)
   {
        for(Employee emp:emps)
        {
            if(emp!=null)
            {
                if(emp.getId()==(empid))
                {
                    return emp;
                }
            }
        }
        return null;
   }
   //calculate total salary of employees in department
   public double getTotalSalary()
   {
        double total_salary=0.0;
        for(int i=0;i<=lastempindex;i++)
        {
            total_salary+=emps[i].getSalary();
        }
        return total_salary;
    }

    //calculate avg salary 
    public double getAvgSalary()
    {
        if(lastempindex>-1)
        {
            return getTotalSalary()/(lastempindex+1);
        }
        return 0.0;
    }

    @Override
    public String toString()
    {
        return name;
    }
}
