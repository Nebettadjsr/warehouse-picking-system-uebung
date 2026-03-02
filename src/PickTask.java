public class PickTask {
    private Location  location;
    private String sku;
    private  String name;
    private int requestedQty;
    private int pickedQty;
    private int orderId;
    public Order.Priority priority;
    public enum Status {OK, PARTIAL, OUT_OF_STOCK}
    private  Status status;

    public PickTask(Location location, String sku, String name, int requestedQty, int pickedQty, int orderId, Order.Priority priority) {
        this.location     = location;
        this.sku          = sku;
        this.name         = name;
        this.requestedQty = requestedQty;
        this.pickedQty    = pickedQty;
        this.orderId      = orderId;
        this.priority      = priority;
        setStatus();
    }

    private void setStatus (){
        if (requestedQty == pickedQty){
            this.status = Status.OK;
        } else if (pickedQty == 0) {
            this.status = Status.OUT_OF_STOCK;
        } else this.status = Status.PARTIAL;
    }

    public Location getLocation() {
        return location;
    }

    public Status getStatus() {
        return status;
    }

    public int getOrderId() {
        return orderId;
    }

    public int getRequestedQty() {
        return requestedQty;
    }

    public int getPickedQty() {
        return pickedQty;
    }

    public String getSku() {
        return sku;
    }


    @Override
    public String toString() {
        return "Pick Task Prio: %-8s | %s | SKU: %-5s | %-10s | req Qty: %-3d | pick Qty: %-3d | Order ID: %-3d | Status: %s".formatted(priority, location, sku, name, requestedQty, pickedQty, orderId, status);
    }
}
