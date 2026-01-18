public class Formulas2 extends Formulas1 {
    private double t;

    public Formulas2(double x, double y, double z, double t) {
        super(x, y, z);
        this.t = t;
    }

    @Override
    public double delta() {
        return x + y + z + t;
    }

    @Override
    public double alpha() {
        return (x * y) + (z * t);
    }

    public double omega(double n) {
        return (x + y + z) * n;
    }
}
