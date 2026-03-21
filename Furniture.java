public interface Furniture {
    double accept(ShippingCostVisitor visitor);
    String getName();
    double getSize();        // in cubic meters (for demo)
    double getWeight();      // in kg
}