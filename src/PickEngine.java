import java.util.*;

public class PickEngine {

    public List<PickTask> generatePickTasks(List<Order> orders, Map<String, Product> catalog) {

        List<PickTask> pickyTasks = new ArrayList<>();
        orders.sort(Comparator.comparing(Order::getPriority).reversed());
        for (Order eachorder : orders) {
            for (Order.OrderLine eachorderline : eachorder.getOrderLines()) {
                if (catalog.get(eachorderline.getSku()) == null) {
                    System.out.println("unknown sku: %s from Order: %d".formatted(eachorderline.getSku(), eachorder.getOrderId()));
                } else {
                    var      item     = catalog.get(eachorderline.getSku());
                    var      picked   = item.reserve(eachorderline.getQty());
                    PickTask pickTask = new PickTask(item.getLocation(), item.getSku(), item.getName(), eachorderline.getQty(), picked, eachorder.getOrderId(), eachorder.getPriority());
                    pickyTasks.add(pickTask);
                }
            }
        }
        pickyTasks.sort(Comparator.comparing(PickTask::getLocation));
        return pickyTasks;
    }

    public void printPicklist(List<PickTask> pickyTasks){
        boolean printIssues = false;
        for (PickTask.Status status : PickTask.Status.values()){
            boolean printedHeader = false;

            if (status == PickTask.Status.OK){
                System.out.println("COMPLETE PICKTASKS: STATUS OK");
                printOkByZone(pickyTasks);
            } else {
                for (PickTask eachPickTask : pickyTasks) {
                    if (eachPickTask.getStatus() == status) {
                        if (!printedHeader) {
                            System.out.println("%n%s Orders".formatted(status).toUpperCase());
                            printedHeader = true;
                            printIssues = true;
                        }
                        System.out.println(eachPickTask);
                    }
                }
            }
        }
        if (printIssues) {
            printIssues(pickyTasks);
        }
    }

    private void printOkByZone(List<PickTask> tasks){
        for (Location.Zone zone : Location.Zone.values()){
            boolean printedHeader = false;

            for (PickTask eachPickTask : tasks){
                if (eachPickTask.getLocation().getZone().equals(zone) & eachPickTask.getStatus() == PickTask.Status.OK){
                    if (!printedHeader){
                        System.out.println("%n === ZONE %s ===".formatted(zone));
                        printedHeader = true;
                    }
                    System.out.println(eachPickTask);
                }
            }
        }
    }

    private void printIssues (List<PickTask> pickyTasks){
        pickyTasks.sort(Comparator.comparing(PickTask::getOrderId));
        System.out.printf("%nISSUES BY ORDER:");
        int currentOrderId = -1;

        for (PickTask eachPickTask : pickyTasks) {
            if (eachPickTask.getStatus() != PickTask.Status.OK){
                int orderId = eachPickTask.getOrderId();
                if (orderId != currentOrderId){
                    System.out.printf("%n%nORDER %d:", orderId);
                    currentOrderId = orderId;
                }
                int missing = eachPickTask.getRequestedQty() - eachPickTask.getPickedQty();
                System.out.printf("%nSKU: %s | reqQty: %d | avQty: %d | Missing: %d",
                                  eachPickTask.getSku(),eachPickTask.getRequestedQty(),
                                  eachPickTask.getPickedQty(), missing);
            }
        }
    }
}
