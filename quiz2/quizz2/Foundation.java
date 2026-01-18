public abstract class Foundation {

    protected double x, y;

    public Foundation(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public abstract double delta();
    public abstract double alpha();
}
