package thread;

import model.Item;

import java.util.Map;

public class StockMonitoringThread extends Thread {

    private final Map<String, Item> items;
    private final int threshold; // 경고 기준 재고
    private volatile boolean running = true;

    public StockMonitoringThread(Map<String, Item> items, int threshold) {
        this.items = items;
        this.threshold = threshold;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(30000); // 30초마다 실행
                System.out.println("\n[재고모니터링] 재고 점검 중...");
                boolean lowStockFound = false;

                for (Item item : items.values()) {
                    int currentStock = item.getQuantity();
                    if (currentStock <= threshold) {
                        System.out.println("[재고경고] " + item.getName() + ": " + currentStock + "개 (기준: " + threshold + "개)");
                        lowStockFound = true;
                    }
                }

                if (!lowStockFound) {
                    System.out.println("[재고양호] 모든 상품 재고가 충분합니다.");
                }

            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public void stopMonitoring() {
        running = false;
    }
}
