package model;

public class Person {
    private String name;
    private Account account;

    public Person(String name) {
        this.name = name;
        account = new Account(0);
    }

    public String getName() {
        return name;
    }

    public Account getAccount() {
        return account;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAccount(Account account) {
        this.account = account;
    }
}
