import java.util.*;
public class Operator {
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		   
		        Scanner scan = new Scanner(System.in);
		        DVD[] data = new DVD[5];
		        int counter = 0;

		        for (int i = 0; i < 3; i++) {
		            System.out.println("Enter ID number of DVD:");
		            int idnumber = scan.nextInt();
		            System.out.println("Enter DVD name:");
		            String name = scan.next();
		            System.out.println("Publishing year of DVD:");
		            int year = scan.nextInt();
		            System.out.println("How many customer bought the DVD:");
		            int sell = scan.nextInt();
		            data[counter] = new DVD(idnumber, name, year, sell);
		            counter++;
		        }

		        System.out.println("Welcome to Database");
		        boolean keep = true;

		        while (keep) {
		            System.out.println("Function Menu:");
		            System.out.println("1) Add DVD");
		            System.out.println("2) Show knowledge");
		            System.out.println("3) Search data from name");
		            System.out.println("4) Exit the program");
		            System.out.print("The selected menu is : ");
		            int select = scan.nextInt();

		            if (select == 1) {
		                if (counter < 5) {
		                    System.out.println("Enter ID number of DVD:");
		                    int idnumber = scan.nextInt();
		                    System.out.println("Enter DVD name:");
		                    String name = scan.next();
		                    System.out.println("Publishing year of DVD:");
		                    int year = scan.nextInt();
		                    System.out.println("How many customer bought the DVD:");
		                    int sell = scan.nextInt();
		                    data[counter] = new DVD(idnumber, name, year, sell);
		                    counter++;
		                } else {
		                    System.out.println("The storage limit is full. You can not store any additional DVD data");
		                }
		            } else if (select == 2) {
		                for (int i = 0; i < counter; i++) {
		                    data[i].showknowledge();
		                }
		                System.out.println("Exit the program");
		                keep = false;
		            } else if (select == 3) {
		                System.out.println("Enter name:");
		                String sname = scan.next();
		                boolean found = false;
		                for (int i = 0; i < counter; i++) {
		                    if (data[i].getName().equals(sname)) {
		                        data[i].showknowledge();
		                        found = true;
		                        break;
		                    }
		                }
		                if (!found) {
		                    System.out.println("Data is not found");
		                }
		                System.out.println("Exit the program");
		                keep = false;
		            } else if (select == 4) {
		                System.out.println("Exit the program");
		                keep = false;
		            }
		        }
		        scan.close();
		   
		
	        

	}

}
