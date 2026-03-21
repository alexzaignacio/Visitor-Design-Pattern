import java.util.ArrayList;
import java.util.List;

public class ECommerceShippingDemo {
    public static void main(String[] args) {
        List<Furniture> cart = new ArrayList<>();

        cart.add(new Chair("Modern Wooden Chair", 0.3, 8.5));
        cart.add(new Table("Dining Table 6 Seater", 1.8, 45.0));
        cart.add(new Sofa("Large 3-Seater Sofa", 2.5, 65.0));
        cart.add(new Chair("Office Ergonomic Chair", 0.4, 12.0));

        ShippingCostVisitor shippingVisitor = new FurnitureShippingCostVisitor(1200); // 1200 km

        System.out.println("=== Furniture Shipping Cost Calculation ===\n");

        double totalShipping = 0.0;

        for (Furniture item : cart) {
            double cost = item.accept(shippingVisitor);
            System.out.printf("%-30s | Size: %.1fm³ | Weight: %.1fkg | Shipping: $%.2f%n",
                    item.getName(), item.getSize(), item.getWeight(), cost);
            totalShipping += cost;
        }

        System.out.println("\nTotal Shipping Cost for the order: $" + String.format("%.2f", totalShipping));
    }
}