package thread;

import model.Cashier;
import model.Customer;
import model.Item;

public class PaymentProcessingThread extends Thread {

    private final Cashier cashier;
    private final Customer customer;
    private final Item item;
    private final int quantity;
    private final String paymentMethod;

    public PaymentProcessingThread(Cashier cashier, Customer customer, Item item, int quantity, String paymentMethod) {
        this.cashier = cashier;
        this.customer = customer;
        this.item = item;
        this.quantity = quantity;
        this.paymentMethod = paymentMethod;
    }

    @Override
    public void run() {
        cashier.processPayment(customer, item, quantity, paymentMethod);
    }
}
