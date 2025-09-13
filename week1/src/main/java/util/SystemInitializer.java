package util;

import model.Cashier;
import model.InventoryManager;
import model.Item;
import thread.AutoOrderThread;
import thread.StockMonitoringThread;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SystemInitializer {

    // 상품 초기화
    public static Map<String, Item> initializeItems() {
        Map<String, Item> items = new ConcurrentHashMap<>();
        items.put("콜라", new Item("콜라", 1200, 15));
        items.put("라면", new Item("라면", 800, 20));
        items.put("과자", new Item("과자", 1500, 10));
        items.put("우유", new Item("우유", 2000, 8));

        System.out.println("초기 상품 등록 완료: " + items.size() + "종");
        return items;
    }

    // 직원 초기화
    public static StaffInfo initializeStaff() {
        Cashier cashier = new Cashier("김계산", 2500000);
        InventoryManager inventoryManager = new InventoryManager("박재고", 2800000);

        System.out.println("직원 배치 완료:");
        System.out.println("- 계산원: " + cashier.getName());
        System.out.println("- 재고관리자: " + inventoryManager.getName());

        return new StaffInfo(cashier, inventoryManager);
    }

    // 백그라운드 스레드 시작
    public static ThreadInfo startBackgroundThreads(Map<String, Item> items) {
        StockMonitoringThread stockMonitor = new StockMonitoringThread(items, 5);
        AutoOrderThread autoOrder = new AutoOrderThread(items, 3, 10);

        stockMonitor.start();
        autoOrder.start();

        System.out.println("백그라운드 스레드 시작 (재고모니터링: 30초, 자동발주: 60초)");

        return new ThreadInfo(stockMonitor, autoOrder);
    }

    // 직원 정보를 담는 클래스
    public static class StaffInfo {
        public final Cashier cashier;
        public final InventoryManager inventoryManager;

        public StaffInfo(Cashier cashier, InventoryManager inventoryManager) {
            this.cashier = cashier;
            this.inventoryManager = inventoryManager;
        }
    }

    // 스레드 정보를 담는 클래스
    public static class ThreadInfo {
        public final StockMonitoringThread stockMonitor;
        public final AutoOrderThread autoOrder;

        public ThreadInfo(StockMonitoringThread stockMonitor, AutoOrderThread autoOrder) {
            this.stockMonitor = stockMonitor;
            this.autoOrder = autoOrder;
        }
    }
}
