public class Microwave extends Appliance{
	

	

	    private int volume;
	    private boolean hasGrillMode;

	    public Microwave(String brand, int wattage, int volume, boolean hasGrillMode) {
	        super(brand, wattage);
	        this.volume = volume;
	        this.hasGrillMode = hasGrillMode;
	    }

	    public int getVolume() {
	        return volume;
	    }

	    @Override
	    public int compareTo(Appliance other) {
	        Microwave o = (Microwave) other;

	        if (o.volume > this.volume) return -1;
	        else if (o.volume < this.volume) return 1;
	        return 0;
	    }

	    @Override
	    public boolean equals(Appliance other) {
	        if (!(other instanceof Microwave)) return false;

	        Microwave m = (Microwave) other;

	        return this.brand.equals(m.brand) &&
	               this.wattage == m.wattage &&
	               this.volume == m.volume &&
	               this.hasGrillMode == m.hasGrillMode;
	    }

	    @Override
	    public String toString() {
	        return "Microwave: brand: " + brand +
	                ", wattage: " + wattage +
	                ", volume: " + volume +
	                ", hasGrillMode: " + hasGrillMode;
	    }
	}
	

