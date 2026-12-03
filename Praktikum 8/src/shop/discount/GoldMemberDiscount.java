package shop.discount;

public class GoldMemberDiscount implements DiscountStrategy {
    private final int percent;

    public GoldMemberDiscount(int percent) {
        this.percent = percent;
    }

    @Override
    public long apply(long subtotal) {
        return subtotal * percent / 100;
    }
}
