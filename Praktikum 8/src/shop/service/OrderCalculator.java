package shop.service;

import shop.model.Order;
import shop.model.DigitalProduct;
import shop.model.Shippable;
import shop.discount.DiscountStrategy;
import shop.shipping.ShippingRate;
import shop.shipping.StandardShippingRate;

public class OrderCalculator {
    private final ShippingRate shippingRate;
    private final DiscountStrategy discountStrategy;

    public OrderCalculator(long ratePerKg) {
        this(ratePerKg, 0);
    }

    public OrderCalculator(long ratePerKg, int goldPercent) {
        this(new StandardShippingRate(ratePerKg),
                new shop.discount.GoldMemberDiscount(goldPercent));
    }

    public OrderCalculator(ShippingRate shippingRate, DiscountStrategy discountStrategy) {
        this.shippingRate = shippingRate;
        this.discountStrategy = discountStrategy;
    }

    public Bill calculateBill(Order order, DiscountStrategy discount) {
        long subtotal = 0;
        int grams = 0;
        for (Order.Line line : order.lines()) {
            subtotal += line.total();
            if (line.product() instanceof Shippable shippable) {
                grams += shippable.getWeightGram() * line.qty();
            }
        }
        long discountAmount = discount.apply(subtotal);
        long shipping = shippingRate.calculate(grams);
        long total = subtotal - discountAmount + shipping;
        return new Bill(subtotal, discountAmount, shipping, total);
    }
}
