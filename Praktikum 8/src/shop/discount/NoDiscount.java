package shop.discount;

public class NoDiscount implements DiscountStrategy {
    @Override
    public long apply(long subtotal) {
        return 0;
    }
}
