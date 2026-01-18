public abstract class  Employee implements IPayment {
	

	    private String name;
	    private String employeeID;
	    protected double salary;

	    public Employee(String name, String employeeID, double salary) {
	        this.name = name;
	        this.employeeID = employeeID;
	        this.salary = salary;
	    }

	   
	    public abstract void calculateSalary();
	    public abstract void displayEmployeeDetails();

	    
	    @Override
	    public double calculateTax(double salary) {

	        double taxRate;
	        if (salary < 30000) {
	            taxRate = 0.10;
	            System.out.println("Tax Rate: %10");
	        } else {
	            taxRate = 0.20;
	            System.out.println("Tax Rate: %20");
	        }

	        double deduction = salary * taxRate;
	        this.salary = salary - deduction;   

	        System.out.println("Deduction Amount: " + deduction + " TL");
	        System.out.println("Remaining Salary: " + this.salary + " TL");
	        System.out.println(); 

	        return deduction;
	    }

	    
	    public String getName() { 
	    	return name; }

	    public String getEmployeeID() { 
	    	return employeeID; }

	    public double getSalary() { 
	    	return salary; }

	    public void setSalary(double salary) { 
	    	this.salary = salary; }
	}

