public class Formulas1 extends Foundation {
    protected double z;

    public Formulas1(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    @Override
    public double delta() {
        return x + y + z;
    }

    @Override
    public double alpha() {
        return x * y * z;
    }

    public double theta() {
        return (x + y) * z;
    }
}
