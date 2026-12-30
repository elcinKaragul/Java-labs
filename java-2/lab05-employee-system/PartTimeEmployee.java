public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String name, int employeeID, double hourlyRate, int hoursWorked) {
        super(name, employeeID, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateSalary() {
        System.out.println(this.getClass().getSimpleName() + " method is invoked");
        return hourlyRate * hoursWorked;
    }
 
    public void increaseHours(int addedHours) {
        System.out.println(this.getClass().getSimpleName() + " method is invoked");
        addedHours += 10; 
        System.out.println("Inside method, addedHours = " + addedHours);
        hoursWorked += addedHours; 
}
}
