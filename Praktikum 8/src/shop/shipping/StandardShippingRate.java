package shop.shipping;

public class StandardShippingRate implements ShippingRate {
    private final long ratePerKg;

    public StandardShippingRate(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long calculate(int grams) {
        return grams == 0 ? 0 : ((grams + 999) / 1000) * ratePerKg;
    }
}
