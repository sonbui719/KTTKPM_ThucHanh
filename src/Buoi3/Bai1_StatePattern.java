// Bai1_StatePattern.java
package Buoi3;

interface OrderState {
    void next(OrderContext order);
    void cancel(OrderContext order);
    String getStateName();
}

class OrderContext {
    private String orderId;
    private OrderState state;

    public OrderContext(String orderId) {
        this.orderId = orderId;
        this.state = new NewOrderState();
    }

    public String getOrderId() {
        return orderId;
    }

    public void setState(OrderState state) {
        this.state = state;
    }

    public void nextState() {
        state.next(this);
    }

    public void cancelOrder() {
        state.cancel(this);
    }

    public void showState() {
        System.out.println("Đơn hàng " + orderId + " đang ở trạng thái: " + state.getStateName());
    }
}

class NewOrderState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Kiểm tra thông tin đơn hàng...");
        order.setState(new ProcessingState());
        System.out.println("=> Chuyển sang trạng thái: Đang xử lý");
    }

    @Override
    public void cancel(OrderContext order) {
        order.setState(new CancelledState());
        System.out.println("Đơn hàng đã bị hủy.");
    }

    @Override
    public String getStateName() {
        return "Mới tạo";
    }
}

class ProcessingState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Đóng gói và vận chuyển đơn hàng...");
        order.setState(new DeliveredState());
        System.out.println("=> Chuyển sang trạng thái: Đã giao");
    }

    @Override
    public void cancel(OrderContext order) {
        order.setState(new CancelledState());
        System.out.println("Hủy đơn hàng và hoàn tiền cho khách.");
    }

    @Override
    public String getStateName() {
        return "Đang xử lý";
    }
}

class DeliveredState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Đơn hàng đã giao xong, không thể chuyển tiếp.");
    }

    @Override
    public void cancel(OrderContext order) {
        System.out.println("Đơn hàng đã giao, không thể hủy.");
    }

    @Override
    public String getStateName() {
        return "Đã giao";
    }
}

class CancelledState implements OrderState {
    @Override
    public void next(OrderContext order) {
        System.out.println("Đơn hàng đã hủy, không thể xử lý tiếp.");
    }

    @Override
    public void cancel(OrderContext order) {
        System.out.println("Đơn hàng đã ở trạng thái hủy.");
    }

    @Override
    public String getStateName() {
        return "Hủy";
    }
}

public class Bai1_StatePattern {
    public static void main(String[] args) {
        OrderContext order = new OrderContext("DH001");

        order.showState();
        order.nextState();   // Mới tạo -> Đang xử lý
        order.showState();
        order.nextState();   // Đang xử lý -> Đã giao
        order.showState();

        System.out.println("\n--- Ví dụ hủy đơn ---");
        OrderContext order2 = new OrderContext("DH002");
        order2.showState();
        order2.nextState();      // sang Đang xử lý
        order2.cancelOrder();    // hủy
        order2.showState();
    }
}