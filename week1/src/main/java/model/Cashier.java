package model;

public class Cashier extends Employee {
    // 결제처리 시간
    private static final int PAYMENT_PROCESSING_TIME = 10000;

    public Cashier(String name, int salary) {
        super(name, salary, 2);
    }

    // 결제 처리 (10초 소요)
    public boolean processPayment(Customer customer, Item item, int quantity, String paymentMethod) {
        logPaymentStart(customer, item, quantity);

        try {
            Thread.sleep(PAYMENT_PROCESSING_TIME);

            int totalAmount = calculateTotalAmount(item, quantity);

            // 1단계: 결제 처리
            PaymentResult paymentResult = processPaymentMethod(customer, totalAmount, paymentMethod);
            if (!paymentResult.sucess()) {
                return false;
            }

            // 2단계: 재고 차감
            boolean stockReduced = item.reduceStock(quantity);
            if (!stockReduced) {
                rollbackPayment(customer, totalAmount, paymentMethod);
                logPaymentFailure("재고 부족으로 결제 취소");
                return false;
            }

            // 3단계: 결제 완료
            logPaymentSuccess(customer, item, quantity, totalAmount);
            return true;

        } catch (InterruptedException e) {
            logPaymentInterruption(customer);
            return false;
        }
    }

    // 총 결제 금액 계산 - 구매 수량 * 판매 가격
    private int calculateTotalAmount(Item item, int quantity) {
        return item.getPrice() * quantity;
    }

    // 결제 방법에 따른 결제 처리
    private PaymentResult processPaymentMethod(Customer customer, int totalAmount, String paymentMethod) {
        if ("현금".equals(paymentMethod)) {
            return processCashPayment(customer, totalAmount);
        } else if ("카드".equals(paymentMethod)) {
            return processCardPayment();
        }
        return new PaymentResult(false, "지원하지 않는 결제 방법");
    }

    private PaymentResult processCashPayment(Customer customer, int totalAmount) {
        if (customer.getAccount().getBalance() >= totalAmount) {
            customer.getAccount().withdraw(totalAmount);
            return new PaymentResult(true, "현금 결제 성공");
        } else {
            String message = "잔액 부족 - 필요: " + totalAmount + "원, 보유: " +
                    customer.getAccount().getBalance() + "원";
            logPaymentFailure(message);
            return new PaymentResult(false, message);
        }
    }

    private PaymentResult processCardPayment() {
        // 카드는 항상 성공으로 가정
        return new PaymentResult(true, "카드 결제 성공");
    }

    private void rollbackPayment(Customer customer, int totalAmount, String paymentMethod) {
        if ("현금".equals(paymentMethod)) {
            customer.getAccount().deposit(totalAmount);
        }
    }



    // 로깅 메서드들
    private void logPaymentStart(Customer customer, Item item, int quantity) {
        System.out.println("[결제시작] 계산원: " + super.getName() + " | 고객: " + customer.getName() +
                " | 상품: " + item.getName() + " " + quantity + "개");
    }

    private void logPaymentSuccess(Customer customer, Item item, int quantity, int totalAmount) {
        System.out.println("[결제완료] " + customer.getName() + " | " +
                item.getName() + " " + quantity + "개 | " + totalAmount + "원");
    }

    private void logPaymentFailure(String reason) {
        System.out.println("[결제실패] " + reason);
    }

    private void logPaymentInterruption(Customer customer) {
        System.out.println("[결제중단] " + customer.getName() + "의 결제가 중단되었습니다.");
    }
}
