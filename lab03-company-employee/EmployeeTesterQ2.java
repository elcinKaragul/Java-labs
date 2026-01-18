public class EmployeeTesterQ2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = "NVIDIA";
        int code = 64441;
        double scale = 4.0;

        
        Company nvidia = new Company(name, code, scale);

        Employee s1 = new Employee(2025, "Ali", nvidia);
        s1.setRate1(70);
        s1.setRate1(120);
        s1.setRate2(50);
        s1.setRate3(90);

        System.out.println(s1);
        s1.displayRates();

        System.out.println();

        Company amd = new Company("AMD", 12199, 200);
        Employee s2 = new Employee(2024, "Zeynep", amd);

       
        s2.updateRates(100, 70, 80);
        s2.updateRates(100, -5, 80);

        System.out.println(s2);
        s2.displayRates();

	}

}
