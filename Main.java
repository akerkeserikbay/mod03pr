import java.util.*;

//ORDER
class OrderItem {
    private String name;
    private int quantity;
    private double price;

    public OrderItem(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public double getTotalPrice() {
        return quantity * price;
    }
}

class Order {
    private List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        return items.stream()
                .mapToDouble(OrderItem::getTotalPrice)
                .sum();
    }
}

// PAYMENT
interface IPayment {
    void processPayment(double amount);
}

class CreditCardPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата картой: " + amount);
    }
}

class PayPalPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Оплата через PayPal: " + amount);
    }
}

class BankTransferPayment implements IPayment {
    @Override
    public void processPayment(double amount) {
        System.out.println("Банковский перевод: " + amount);
    }
}

// DELIVERY
interface IDelivery {
    void deliver(Order order);
}

class CourierDelivery implements IDelivery {
    @Override
    public void deliver(Order order) {
        System.out.println("Доставка курьером");
    }
}

class PostDelivery implements IDelivery {
    @Override
    public void deliver(Order order) {
        System.out.println("Доставка почтой");
    }
}

class PickUpPointDelivery implements IDelivery {
    @Override
    public void deliver(Order order) {
        System.out.println("Самовывоз из пункта выдачи");
    }
}

//NOTIFICATION
interface INotification {
    void sendNotification(String message);
}

class EmailNotification implements INotification {
    @Override
    public void sendNotification(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsNotification implements INotification {
    @Override
    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}

// DISCOUNT
interface DiscountStrategy {
    double applyDiscount(double total);
}

class NoDiscount implements DiscountStrategy {
    @Override
    public double applyDiscount(double total) {
        return total;
    }
}

class PercentageDiscount implements DiscountStrategy {
    private double percent;

    public PercentageDiscount(double percent) {
        this.percent = percent;
    }

    @Override
    public double applyDiscount(double total) {
        return total - (total * percent / 100);
    }
}

// MAIN
public class Main {
    public static void main(String[] args) {

        Order order = new Order();
        order.addItem(new OrderItem("Ноутбук", 1, 300000));
        order.addItem(new OrderItem("Мышка", 1, 5000));

        double total = order.calculateTotal();

        DiscountStrategy discount = new PercentageDiscount(10);
        double finalAmount = discount.applyDiscount(total);

        IPayment payment = new CreditCardPayment();
        payment.processPayment(finalAmount);

        IDelivery delivery = new CourierDelivery();
        delivery.deliver(order);

        INotification notification = new EmailNotification();
        notification.sendNotification(
                "Ваш заказ оформлен. Итоговая сумма: " + finalAmount
        );
    }
}
