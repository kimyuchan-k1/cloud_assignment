package model;

import java.util.List;

public class InventoryManager extends Employee {

    public InventoryManager(String name, int salary) {
        super(name, salary, 3);
    }

    // 수동 발주
    public void addStock(Item item, int quantity) {
        item.addStock(quantity);
        System.out.println("[수동발주] " + super.getName() + "이(가) " + item.getName() + " " + quantity + "개 추가");
    }
}
