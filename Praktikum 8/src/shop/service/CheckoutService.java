package shop.service;

import shop.exception.PaymentFailedException;
import shop.discount.DiscountStrategy;
import shop.model.Order;
import shop.payment.PaymentMethod;

/**
 * Mengorkestrasi perhitungan, pembayaran, pencetakan invoice, dan notifikasi.
 */
public class CheckoutService {
    private final OrderCalculator calculator;
    private final InvoicePrinter printer;
    private final Notifier notifier;

    public CheckoutService(OrderCalculator calculator, InvoicePrinter printer, Notifier notifier) {
        this.calculator = calculator;
        this.printer = printer;
        this.notifier = notifier;
    }

    public long process(Order order, DiscountStrategy discount, PaymentMethod payment)
            throws PaymentFailedException {
        Bill bill = calculator.calculateBill(order, discount);
        payment.pay(bill.total());
        printer.print(order, bill, payment.name());
        notifier.notifyPaid(order, bill.total());
        return bill.total();
    }

    public long checkout(Order order, DiscountStrategy discount, PaymentMethod payment)
            throws PaymentFailedException {
        return process(order, discount, payment);
    }
}
