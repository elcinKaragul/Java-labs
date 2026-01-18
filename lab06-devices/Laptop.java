public class Laptop extends Computer {

    public Laptop(String brand, int manufacturingYear, double price, String segment) {
        super(brand, manufacturingYear, price, segment);
    }

    public double marketValueLossRate() {

        if (getPrice() > 1000 && getManufacturingYear() > 2018)
            return 1.6;

        else if (getPrice() > 1000 && getManufacturingYear() <= 2018)
            return 2.0;

        else
            return 1.1;
    }

    @Override
    public int environmentalImpact() {
        return 10;
    }

    @Override
    public String toString() {
        return super.toString().replace("Computer", "Laptop");
    }
}
