package shop.discount;

public interface DiscountStrategy {
    long apply(long subtotal);
}
