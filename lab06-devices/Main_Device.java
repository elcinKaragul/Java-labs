import java.util.Scanner;

public class Main_Device {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Computer c1 = new Computer("HP", 2022, 1500, "high-level");
        Computer c2 = new Computer("Lenovo", 2020, 850, "entry-level");

        
        
        Scanner sc = new Scanner(System.in);
        Device[] devices = new Device[200];
        int count = 0;

        while (true) {

            System.out.print("What is the type of the device? (Computer, Printer, Laptop or exit): ");
            String type = sc.nextLine();

            if (type.equalsIgnoreCase("exit")) break;

            System.out.print("Enter the brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter the segment (entry-level or high-level): ");
            String segment = sc.nextLine();

            System.out.print("Enter the manufacturing year: ");
            int year = Integer.parseInt(sc.nextLine());

            System.out.print("Enter the price: ");
            double price = Double.parseDouble(sc.nextLine());

            Device obj = null;

            if (type.equalsIgnoreCase("Computer")) {
                obj = new Computer(brand, year, price, segment);

            } else if (type.equalsIgnoreCase("Printer")) {
                obj = new Printer(brand, year, price, segment);

            } else if (type.equalsIgnoreCase("Laptop")) {
                obj = new Laptop(brand, year, price, segment);
            }

            devices[count] = obj;
            count++;

            System.out.println();
        }

        
        for (int i = 0; i < count; i++) {

            System.out.println((i + 1) + "th vehicle:");
            System.out.println(devices[i].toString());

            System.out.println("Tax cost is: " + devices[i].taxCalculator());
            System.out.println("Environmental impact index: " + devices[i].environmentalImpact());

            if (devices[i] instanceof Laptop) {
                Laptop l = (Laptop) devices[i];
                System.out.println("Market value loss rate is: " + l.marketValueLossRate());
            }

            System.out.println();
        }

        sc.close();
        
        
    

	}

}
