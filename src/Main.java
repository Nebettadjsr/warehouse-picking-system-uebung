import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {


    static void main(String[] args) {
        Location locA0101 = new Location(Location.Zone.A, 1, 1);
        Location locA0102 = new Location(Location.Zone.A, 1, 2);
        Location locA0201 = new Location(Location.Zone.A, 2, 1);
        Location locB0101 = new Location(Location.Zone.B, 1, 1);
        Location locB0201 = new Location(Location.Zone.B, 2, 1);
        Location locC0101 = new Location(Location.Zone.C, 1, 1);

        Product prodScrew   = new Product("A1", "Screws", locA0101, Product.Unit.BOX, 5);
        Product prodTape    = new Product("B2", "Tape", locA0102, Product.Unit.PIECE, 2);
        Product prodGloves  = new Product("C3", "Gloves", locB0101, Product.Unit.PIECE, 4);
        Product prodNuts    = new Product("D4", "Nuts", locB0201, Product.Unit.BOX, 1);
        Product prodBolts   = new Product("E5", "Bolts", locA0201, Product.Unit.BOX, 10);
        Product prodMasks   = new Product("F6", "Masks", locC0101, Product.Unit.PIECE, 0); // OUT test

        Map<String, Product> catalog = new HashMap<>();
        catalog.put("A1", prodScrew);
        catalog.put("B2", prodTape);
        catalog.put("C3", prodGloves);
        catalog.put("D4", prodNuts);
        catalog.put("E5", prodBolts);
        catalog.put("F6", prodMasks);

        List<Order.OrderLine> lines1 = List.of(
                new Order.OrderLine("A1", 3),  // OK
                new Order.OrderLine("B2", 1),  // OK
                new Order.OrderLine("C3", 2)   // OK
                                              );
        Order order1 = new Order(1, lines1, Order.Priority.NORMAL);

        List<Order.OrderLine> lines2 = List.of(
                new Order.OrderLine("A1", 3),  // PARTIAL (nur 2 übrig)
                new Order.OrderLine("B2", 2),  // PARTIAL / OUT
                new Order.OrderLine("D4", 1)   // OK (Stock 1)
                                              );
        Order order2 = new Order(2, lines2, Order.Priority.HIGH);

        List<Order.OrderLine> lines3 = List.of(
                new Order.OrderLine("C3", 3),  // PARTIAL (Restbestand)
                new Order.OrderLine("F6", 2),  // OUT_OF_STOCK
                new Order.OrderLine("E5", 5)   // OK
                                              );
        Order order3 = new Order(3, lines3, Order.Priority.LOW);

        List<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);
        orders.add(order3);

        PickEngine somePickyThing = new PickEngine();
        List<PickTask> tasks = somePickyThing.generatePickTasks(orders, catalog);
        somePickyThing.printPicklist(tasks);

//        System.out.println("Remaining stock:");
//        catalog.values().forEach(p -> System.out.println(p.getSku() + " -> " + p.getStock()));
    }
}
