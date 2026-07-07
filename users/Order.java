//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower
public class Order {
    boolean isFilled;
    double billAmount;
    String shipping;

    public Order(boolean filled, double cost, String shippingMethod) {
        if (cost > (double)24.0F) {
            System.out.println("High value item!");
        } else {
            System.out.println("Low value item!");
        }

        this.isFilled = filled;
        this.billAmount = cost;
        this.shipping = shippingMethod;
    }

    public void ship() {
        if (this.isFilled) {
            System.out.println("Shipping");
        } else {
            System.out.println("Order not ready");
        }

        double shippingCost = this.calculateShipping();
        System.out.println("Shipping cost: ");
        System.out.println(shippingCost);
    }

    public double calculateShipping() {
        double shippingCost;
        switch (this.shipping) {
            case "Regular" -> shippingCost = (double)25.0F;
            case "Express" -> shippingCost = (double)286.0F;
            default -> shippingCost = (double)300.0F;
        }

        return shippingCost;
    }

    public static void main(String[] args) {
        Order laptop = new Order(true, (double)54999.0F, "Regular");
        Order phone = new Order(true, (double)13000.0F, "Express");
        laptop.ship();
        phone.ship();
    }
}
