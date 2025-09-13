package thread;

import model.Item;

import java.util.Map;

public class AutoOrderThread extends Thread {
    private final Map<String, Item> items;
    private final int orderThreshold;
    private final int orderAmount;
    private volatile boolean running = true;

    public AutoOrderThread(Map<String, Item> items, int orderThreshold, int orderAmount) {
        this.items = items;
        this.orderThreshold = orderThreshold;
        this.orderAmount = orderAmount;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(60000); // 60초마다 실행

                System.out.println("\n [자동발주] 발주 점검 중...");
                boolean orderPlaced = false;

                for (Item item : items.values()) {
                    int currentStock = item.getQuantity();
                    if (currentStock <= orderThreshold) {
                        item.addStock(orderAmount);
                        System.out.println(" [자동발주] " + item.getName() + " " + orderAmount + "개 자동 발주 완료");
                        orderPlaced = true;
                    }
                }

                if (!orderPlaced) {
                    System.out.println("[발주없음] 발주가 필요한 상품이 없습니다.");
                }

            } catch (InterruptedException e) {
                break;
            }
        }
    }

    public void stopOrdering() {
        running = false;
    }
}
