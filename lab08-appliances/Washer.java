public class Washer extends Appliance  {

	    private int capacity;
	    private double waterUsage;
	    private boolean hasDryerFunction;

	    public Washer(String brand, int wattage, int capacity, double waterUsage, boolean hasDryerFunction) {
	        super(brand, wattage);
	        this.capacity = capacity;
	        this.waterUsage = waterUsage;
	        this.hasDryerFunction = hasDryerFunction;
	    }

	    public int getCapacity() {
	        return capacity;
	    }

	    @Override
	    public int compareTo(Appliance other) {
	        Washer o = (Washer) other;

	        if (o.capacity > this.capacity) return -1;
	        else if (o.capacity < this.capacity) return 1;
	        return 0;
	    }

	    @Override
	    public boolean equals(Appliance other) {
	        if (!(other instanceof Washer)) return false;

	        Washer w = (Washer) other;

	        return this.brand.equals(w.brand) &&
	               this.wattage == w.wattage &&
	               this.capacity == w.capacity &&
	               this.waterUsage == w.waterUsage &&
	               this.hasDryerFunction == w.hasDryerFunction;
	    }

	    @Override
	    public String toString() {
	        return "Washer: brand: " + brand +
	                ", wattage: " + wattage +
	                ", capacity: " + capacity +
	                ", waterUsage: " + waterUsage +
	                ", hasDryerFunction: " + hasDryerFunction;
	    }
	}
	

