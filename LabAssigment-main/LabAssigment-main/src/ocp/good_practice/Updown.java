public class Updown {
    public double processDiscount(double price, DiscountStrategy strat){
        return strat.applyDiscount(price);
    }
}
