package shop.service;

import shop.model.Order;
import java.util.List;
import shop.notify.NotificationChannel;
import shop.notify.SmsChannel;

public class Notifier {
    private final List<NotificationChannel> channels;

    public Notifier() {
        this(List.of(new SmsChannel()));
    }

    public Notifier(List<NotificationChannel> channels) {
        this.channels = List.copyOf(channels);
    }

    public void notifyPaid(Order order, long amount) {
        for (NotificationChannel channel : channels) {
            channel.send(order, amount);
        }
    }
}
