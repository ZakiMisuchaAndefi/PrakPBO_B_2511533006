package shop.shipping;

public class SameDayRate implements ShippingRate {
    private final ShippingRate baseRate;
    private final long sameDayFee;

    public SameDayRate(ShippingRate baseRate, long sameDayFee) {
        this.baseRate = baseRate;
        this.sameDayFee = sameDayFee;
    }

    @Override
    public long calculate(int grams) {
        return baseRate.calculate(grams) + (grams == 0 ? 0 : sameDayFee);
    }
}
