public class DVD {
	
	
	    private int id;
	    private String name;
	    private int year;
	    private int sell;

	    public DVD(int id, String name, int year, int sell) {
	        this.id = id;
	        this.name = name;
	        this.year = year;
	        this.sell = sell;
	    }

	    public void showknowledge() {
	        System.out.println("DVD ID:" + id + " DVD name: " + name + " Publishing year: " + year + " How many customer buy the DVD:" + sell);
	        int max = (2025 - year) * 1000;
	        if (max > 0) {
	            double percent = (double) sell / max;
	            System.out.println("Percentage of success: " + percent);
	        } else {
	            System.out.println("Percentage of success: 1.0");
	        }
	    }

	    public String getName() {
	        return name;
	   
	        
	      
	    }
	}


