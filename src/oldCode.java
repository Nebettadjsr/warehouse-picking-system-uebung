import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class oldCode {

    public void printPicklist(List<PickTask> pickyTasks) {
        List<PickTask> ordersWIssuesPART = new ArrayList<>();
        List<PickTask> ordersWIssuesOUT = new ArrayList<>();
        List<PickTask> ordersMissing     = new ArrayList<>();
        System.out.println("COMPLETE PICKTASKS: STATUS OK");
        System.out.println(""); List<PickTask> zoneA = new ArrayList<>();
        List<PickTask> zoneB = new ArrayList<>();
        List<PickTask>                         zoneC = new ArrayList<>();
        List<PickTask> zoneD = new ArrayList<>();
        List<PickTask>                         zoneE = new ArrayList<>();
        /** * for filterkriterium (zone, Status)
         * * for alle tasks * passende ausgabe
         * * Enum.Values
         * */

        for (PickTask eachPickTask : pickyTasks) {

            if (eachPickTask.getStatus() == PickTask.Status.OK) {
                switch (eachPickTask.getLocation().getZone()) {
                    case A -> zoneA.add(eachPickTask);
                    case B -> zoneB.add(eachPickTask);
                    case C -> zoneC.add(eachPickTask);
                    case D -> zoneD.add(eachPickTask);
                    case E -> zoneE.add(eachPickTask);
                }
            } else {
                if (eachPickTask.getStatus() == PickTask.Status.PARTIAL) {
                    ordersWIssuesPART.add(eachPickTask);
                    ordersMissing.add(eachPickTask);
                } else {
                    ordersWIssuesOUT.add(eachPickTask);
                    ordersMissing.add(eachPickTask);
                }
            }
        }
        if (!zoneA.isEmpty()) { //TODO methode auslagern
            System.out.println("=== ZONE A ===");
            for (PickTask eachPickTask : zoneA) {
                System.out.println(eachPickTask);
            }
        }
        if (!zoneB.isEmpty()) {
            System.out.println("=== ZONE B ===");
            for (PickTask eachPickTask : zoneB) {
                System.out.println(eachPickTask);
            }
        }
        if (!zoneC.isEmpty()) {
            System.out.println("=== ZONE C ===");
            for (PickTask eachPickTask : zoneC) {
                System.out.println(eachPickTask);
            }
        }
        if (!zoneD.isEmpty()) {
            System.out.println("=== ZONE D ===");
            for (PickTask eachPickTask : zoneD) {
                System.out.println(eachPickTask);
            }
        }
        if (!zoneE.isEmpty()) {
            System.out.println("=== ZONE E ===");
            for (PickTask eachPickTask : zoneE) {
                System.out.println(eachPickTask);
            }
        }
        if (!ordersWIssuesPART.isEmpty() || !ordersWIssuesOUT.isEmpty()) {
            System.out.println("");
            System.out.println("INCOMPLETE PICKTASKS:");
            System.out.println("");

        }
        if (!ordersWIssuesPART.isEmpty()) {
            System.out.println("Partial Fill Orders:");
            for (PickTask eachPickTaskWIssue : ordersWIssuesPART) {
                System.out.println(eachPickTaskWIssue);
            }
        }
        System.out.println("");
        if (!ordersWIssuesOUT.isEmpty()) {
            System.out.println("Out Of Stock Orders:");
            for (PickTask eachPickTaskWIssue : ordersWIssuesOUT) {
                System.out.println(eachPickTaskWIssue);
            }
        }
        if (!ordersMissing.isEmpty()) {
            System.out.println("");
            System.out.println("ISSUES BY ORDER:");
            System.out.println("");

        }
        Map<Integer, List<PickTask>> issuesByOrder = new HashMap<>();

        for (PickTask t : ordersMissing) {
            int orderId = t.getOrderId();
            if (!issuesByOrder.containsKey(orderId)) {
                issuesByOrder.put(orderId, new ArrayList<>());
            } issuesByOrder.get(orderId).add(t);
        }
        for (var entry : issuesByOrder.entrySet()) {
            int orderId = entry.getKey();
            List<PickTask> tasks = entry.getValue();
            System.out.println("Order " + orderId + ":");

            for (PickTask t : tasks) {
                int missing = t.getRequestedQty() - t.getPickedQty();
                System.out.println(" SKU " + t.getSku() + " missing " + missing);
            }
        }
    }
}
