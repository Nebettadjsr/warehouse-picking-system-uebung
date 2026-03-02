import java.util.List;

public class Order {
    private int orderId;
    public enum Priority {LOW, NORMAL, HIGH}
    private Priority priority;
    private List<OrderLine> orderLines;

    public Order(int orderId, List<OrderLine> orderLines, Priority priority) {
        this.orderId    = orderId;
        this.orderLines = orderLines;
        this.priority = priority;
    }

    public int getOrderId() {
        return orderId;
    }

    public Priority getPriority() {
        return priority;
    }

    public List<OrderLine> getOrderLines() {
        return orderLines;
    }

    static class OrderLine{
        private String sku;
        private int qty;

        public OrderLine(String sku, int qty) {
            this.sku = sku;
            this.qty = qty;
        }

        public String getSku() {
            return sku;
        }

        public int getQty() {
            return qty;
        }
    }
}
