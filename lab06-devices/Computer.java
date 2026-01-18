public class Computer extends Device {

    private String segment;

    public Computer(String brand, int manufacturingYear, double price, String segment) {
        super(brand, manufacturingYear, price);
        this.segment = segment;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    @Override
    public double taxCalculator() {
        if (segment.equalsIgnoreCase("entry-level"))
            return 1.2 * getPrice();
        else
            return 1.4 * getPrice();
    }

    @Override
    public int environmentalImpact() {
        return 8;
    }

    @Override
    public String toString() {
        return super.toString() +
               " Segment: " + segment +
               " Device Type: Computer";
    }
}
