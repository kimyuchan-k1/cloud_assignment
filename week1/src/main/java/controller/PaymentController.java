package controller;

import model.Customer;
import model.Item;
import model.PurchaseInfo;
import model.StockInfo;
import thread.PaymentProcessingThread;
import util.SystemInitializer;

import java.util.Map;

import static util.ConsoleUtil.*;

public class PaymentController {
    private final Map<String, Item> items;
    private final SystemInitializer.StaffInfo staff;
    private final SystemInitializer.ThreadInfo threads;

    public PaymentController() {
        items = SystemInitializer.initializeItems();
        staff = SystemInitializer.initializeStaff();
        threads = SystemInitializer.startBackgroundThreads(items);
    }

    public void start() {
        System.out.println(" === 간단한 결제 시스템 ===\n");

        while (true) {
            showMainMenu();
            int choice = getMenuChoice();

            switch (choice) {
                case 1: handlePurchaseAndPayment(); break;
                case 2: showItemList(items); break;
                case 3: handleStockAddition(); break;
                case 4:
                    shutdown();
                    return;
                default:
                    System.out.println("잘못된 선택입니다.");
            }
        }
    }

    private void handlePurchaseAndPayment() {
        System.out.println("\n=== 상품 구매 & 결제 ===");

        // 1. 구매 정보 입력
        PurchaseInfo purchaseInfo = getPurchaseInfo(items);
        if (purchaseInfo == null) return;

        // 2. 고객 정보 입력
        Customer customer = getCustomerInfo();

        // 3. 결제 방법 선택
        String paymentMethod = getPaymentMethod();

        // 4. 총 금액 표시
        int totalAmount = purchaseInfo.item().getPrice() * purchaseInfo.quantity();
        System.out.println("총 금액: " + totalAmount + "원");

        // 5. 별도 스레드에서 결제 처리
        PaymentProcessingThread paymentThread = new PaymentProcessingThread(
                staff.cashier, customer, purchaseInfo.item(), purchaseInfo.quantity(), paymentMethod);
        paymentThread.start();

        System.out.println("결제 처리 중... (10초 소요)");
    }

    private void handleStockAddition() {
        System.out.println("\n=== 재고 추가 ===");

        StockInfo stockInfo = getStockInfo(items);
        if (stockInfo == null) return;

        staff.inventoryManager.addStock(stockInfo.item(), stockInfo.quantity());
    }

    private void shutdown() {
        System.out.println("시스템을 종료합니다...");
        threads.stockMonitor.stopMonitoring();
        threads.autoOrder.stopOrdering();
    }
}
