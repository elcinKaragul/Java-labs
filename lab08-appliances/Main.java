import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		



		        Scanner input = new Scanner(System.in);
		        List<Appliance> list = new ArrayList<>();

		        while (true) {
		            System.out.println("1. Store a new appliance");
		            System.out.println("2. Delete the appliance");
		            System.out.println("3. Display all appliances");
		            System.out.println("4. Exit");
		            System.out.print("Enter your choice: ");
		            int choice = input.nextInt();
		            input.nextLine();

		            if (choice == 1) {
		                System.out.print("Enter appliance type (1 = Washer, 2 = Microwave): ");
		                int type = input.nextInt();
		                input.nextLine();

		                if (type == 1) {
		                    System.out.print("Enter brand: ");
		                    String brand = input.nextLine();
		                    System.out.print("Enter wattage: ");
		                    int wattage = input.nextInt();
		                    System.out.print("Enter capacity: ");
		                    int capacity = input.nextInt();
		                    System.out.print("Enter water usage: ");
		                    double wu = input.nextDouble();
		                    System.out.print("Has dryer function? (true/false): ");
		                    boolean dryer = input.nextBoolean();

		                    list.add(new Washer(brand, wattage, capacity, wu, dryer));
		                }

		                else if (type == 2) {
		                    System.out.print("Enter brand: ");
		                    String brand = input.nextLine();
		                    System.out.print("Enter wattage: ");
		                    int wattage = input.nextInt();
		                    System.out.print("Enter volume: ");
		                    int volume = input.nextInt();
		                    System.out.print("Has grill mode? (true/false): ");
		                    boolean grill = input.nextBoolean();

		                    list.add(new Microwave(brand, wattage, volume, grill));
		                }

		                System.out.println("Appliance added successfully.");
		            }

		            else if (choice == 2) {

		                System.out.print("Enter appliance type (1 = Washer, 2 = Microwave): ");
		                int type = input.nextInt();
		                input.nextLine();

		                Appliance target = null;

		                if (type == 1) {
		                    System.out.print("Enter brand: ");
		                    String brand = input.nextLine();
		                    System.out.print("Enter wattage: ");
		                    int wattage = input.nextInt();
		                    System.out.print("Enter capacity: ");
		                    int capacity = input.nextInt();
		                    System.out.print("Enter water usage: ");
		                    double wu = input.nextDouble();
		                    System.out.print("Has dryer function? (true/false): ");
		                    boolean dryer = input.nextBoolean();

		                    target = new Washer(brand, wattage, capacity, wu, dryer);
		                }

		                else if (type == 2) {
		                    System.out.print("Enter brand: ");
		                    String brand = input.nextLine();
		                    System.out.print("Enter wattage: ");
		                    int wattage = input.nextInt();
		                    System.out.print("Enter volume: ");
		                    int volume = input.nextInt();
		                    System.out.print("Has grill mode? (true/false): ");
		                    boolean grill = input.nextBoolean();

		                    target = new Microwave(brand, wattage, volume, grill);
		                }

		                boolean removed = false;

		                for (int i = 0; i < list.size(); i++) {
		                    if (list.get(i).equals(target)) {
		                        list.remove(i);
		                        removed = true;
		                        System.out.println("Appliance is deleted");
		                        break;
		                    }
		                }

		                if (!removed)
		                    System.out.println("Appliance not found.");
		            }

		            else if (choice == 3) {
		                for (Appliance a : list) {
		                    System.out.println(a);
		                }
		            }

		            else if (choice == 4) {

		                Washer minW = null, maxW = null;
		                Microwave minM = null, maxM = null;

		                for (Appliance a : list) {

		                    if (a instanceof Washer) {
		                        Washer w = (Washer) a;

		                        if (minW == null || w.compareTo(minW) < 0) minW = w;
		                        if (maxW == null || w.compareTo(maxW) > 0) maxW = w;
		                    }

		                    else if (a instanceof Microwave) {
		                        Microwave m = (Microwave) a;

		                        if (minM == null || m.compareTo(minM) < 0) minM = m;
		                        if (maxM == null || m.compareTo(maxM) > 0) maxM = m;
		                    }
		                }

		                if (minM != null) System.out.println("(Minimum Volume) " + minM);
		                if (maxM != null) System.out.println("(Maximum Volume) " + maxM);

		                if (minW != null) System.out.println("(Minimum Capacity) " + minW);
		                if (maxW != null) System.out.println("(Maximum Capacity) " + maxW);

		                System.out.println("Exiting system...");
		                break;
		            }
		        }

		        input.close();
		    }
}
	


