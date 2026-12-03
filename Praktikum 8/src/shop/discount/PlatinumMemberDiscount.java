package shop.discount;

public class PlatinumMemberDiscount implements DiscountStrategy {
    @Override
    public long apply(long subtotal) {
        return subtotal * 20 / 100;
    }
}
