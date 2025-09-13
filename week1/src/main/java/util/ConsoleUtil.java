package util;

import model.Customer;
import model.Item;
import model.PurchaseInfo;
import model.StockInfo;

import java.util.Map;
import java.util.Scanner;

public class ConsoleUtil {
    private static final Scanner scanner = new Scanner(System.in);

    // 메인 메뉴 출력
    public static void showMainMenu() {
        System.out.println("\n=== 메뉴 ===");
        System.out.println("1. 상품 구매 & 결제");
        System.out.println("2. 상품 목록 조회");
        System.out.println("3. 재고 추가");
        System.out.println("4. 종료");
        System.out.print("선택: ");
    }

    // 상품 목록 출력
    public static void showItemList(Map<String, Item> items) {
        System.out.println("\n=== 상품 목록 ===");
        System.out.println("상품명\t\t가격\t재고");
        System.out.println("─────────────────────");

        for (Item item : items.values()) {
            System.out.printf("%s\t\t%d원\t%d개\n",
                    item.getName(), item.getPrice(), item.getQuantity());
        }
    }

    // 구매 정보 입력 받기
    public static PurchaseInfo getPurchaseInfo(Map<String, Item> items) {
        showItemList(items);

        System.out.print("\n구매할 상품명: ");
        String itemName = scanner.nextLine();

        Item item = items.get(itemName);
        if (item == null) {
            System.out.println("존재하지 않는 상품입니다.");
            return null;
        }

        System.out.print("구매 수량: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (item.getQuantity() < quantity) {
            System.out.println("재고가 부족합니다. (현재: " + item.getQuantity() + "개)");
            return null;
        }

        return new PurchaseInfo(item, quantity);
    }

    // 고객 정보 입력 받기
    public static Customer getCustomerInfo() {
        System.out.print("고객명: ");
        String customerName = scanner.nextLine();
        System.out.print("소지금: ");
        int money = (int) scanner.nextInt();
        scanner.nextLine();

        return new Customer(customerName, 1001, money);
    }

    // 결제 방법 선택
    public static String getPaymentMethod() {
        System.out.println("결제 방법: 1.현금 2.카드");
        int paymentChoice = scanner.nextInt();
        scanner.nextLine();
        return paymentChoice == 1 ? "현금" : "카드";
    }

    // 재고 추가 정보 입력
    public static StockInfo getStockInfo(Map<String, Item> items) {
        showItemList(items);

        System.out.print("\n재고를 추가할 상품명: ");
        String itemName = scanner.nextLine();

        Item item = items.get(itemName);
        if (item == null) {
            System.out.println("존재하지 않는 상품입니다.");
            return null;
        }

        System.out.print("추가할 수량: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        return new StockInfo(item, quantity);
    }

    public static int getMenuChoice() {
        int choice = scanner.nextInt();
        scanner.nextLine();
        return choice;
    }



}
