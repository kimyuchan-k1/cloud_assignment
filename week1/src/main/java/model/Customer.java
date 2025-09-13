package model;

import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {
    private int id;

    public Customer(String name, int id, int money) {
        super(name);
        this.id = id;
        super.getAccount().setBalance(money);
    }

    public int getId() {
        return id;
    }
}
