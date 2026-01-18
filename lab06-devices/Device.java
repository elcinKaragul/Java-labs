public abstract class Device implements Method {

    private String brand;
    private int manufacturingYear;
    private double price;

    public Device(String brand, int manufacturingYear, double price) {
        this.brand = brand;
        this.manufacturingYear = manufacturingYear;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public int getManufacturingYear() {
        return manufacturingYear;
    }

    public double getPrice() {
        return price;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setManufacturingYear(int manufacturingYear) {
        this.manufacturingYear = manufacturingYear;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public abstract double taxCalculator();

    @Override
    public String toString() {
        return "Brand: " + brand +
               " Manufacturing Year: " + manufacturingYear +
               " Price: " + price;
    }
}

