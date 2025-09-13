package model;

import java.util.concurrent.locks.ReentrantLock;

public class Item {
    private String name;
    private int price;
    private volatile int quantity;

    private final ReentrantLock lock = new ReentrantLock();

    public Item(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // 재고 감소
    public boolean reduceStock(int amount) {
        lock.lock();
        try {
            if (quantity >= amount) {
                quantity -= amount;
                System.out.println("[재고차감] " + name + ": " + (quantity + amount) + " → " + quantity + "개");
                return true;
            }
            System.out.println("[재고부족] " + name + " - 요청: " + amount + "개, 현재: " + quantity + "개");
            return false;
        } finally {
            lock.unlock();
        }
    }

    // 재고 추가 (발주 시)
    public void addStock(int amount) {
        lock.lock();
        try {
            quantity += amount;
            System.out.println("[재고추가] " + name + ": " + (quantity - amount) + " → " + quantity + "개");
        } finally {
            lock.unlock();
        }
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

}
