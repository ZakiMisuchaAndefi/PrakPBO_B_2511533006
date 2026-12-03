package shop.payment;

import shop.exception.PaymentFailedException;

public class QrisPayment implements PaymentMethod {
    @Override
    public String name() {
        return "QRIS";
    }

    @Override
    public void pay(long amount) throws PaymentFailedException {
    }
}
