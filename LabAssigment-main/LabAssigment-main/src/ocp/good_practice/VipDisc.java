public class VipDisc implements DiscountStrategy{
    public double applyDiscount(double price) {
        return price * 0.7;
    }
}
