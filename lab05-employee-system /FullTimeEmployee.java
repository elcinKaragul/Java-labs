public class FullTimeEmployee extends Employee {
    private double benefits;

    public FullTimeEmployee(String name, int employeeID, double baseSalary, double benefits) {
        super(name, employeeID, baseSalary);
        this.benefits = benefits;
    }

    @Override
    public double calculateSalary() {
        System.out.println(this.getClass().getSimpleName() + " method is invoked");
        return baseSalary + benefits;
    }
    
    

    public boolean isSameEmployee(Employee other) {
        System.out.println(this.getClass().getSimpleName() + " method is invoked");
        return this.employeeID == other.employeeID && this.name.equals(other.name);
    }
    
}
