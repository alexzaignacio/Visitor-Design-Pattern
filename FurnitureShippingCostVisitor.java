public class FurnitureShippingCostVisitor implements ShippingCostVisitor {

    private final double distanceKm;   // Shipping distance affects bulky items

    public FurnitureShippingCostVisitor(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    @Override
    public double visit(Chair chair) {
        // Chairs are lightweight → flat rate + small weight fee
        return 25.0 + (chair.getWeight() * 0.5);
    }

    @Override
    public double visit(Table table) {
        // Tables are medium → base rate + size-based fee
        return 45.0 + (table.getSize() * 30);
    }

    @Override
    public double visit(Sofa sofa) {
        // Sofas are bulky → distance-based + large size & weight fee
        double base = 80.0;
        double distanceFee = distanceKm * 1.2;
        double sizeFee = sofa.getSize() * 50;
        double weightFee = sofa.getWeight() * 2.0;
        return base + distanceFee + sizeFee + weightFee;
    }
}