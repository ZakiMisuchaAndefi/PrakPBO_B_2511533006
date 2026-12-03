package shop.notify;

import shop.model.Order;

public class WhatsAppChannel implements NotificationChannel {
    @Override
    public void send(Order order, long amount) {
    }
}
