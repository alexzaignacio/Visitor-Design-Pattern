public class Chair implements Furniture {
    private final String name;
    private final double size;   // m³
    private final double weight;

    public Chair(String name, double size, double weight) {
        this.name = name;
        this.size = size;
        this.weight = weight;
    }

    @Override
    public double accept(ShippingCostVisitor visitor) {
        return visitor.visit(this);
    }

    @Override
    public String getName() { return name; }
    @Override
    public double getSize() { return size; }
    @Override
    public double getWeight() { return weight; }
}