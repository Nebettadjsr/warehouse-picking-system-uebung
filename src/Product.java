public class Product {
    private String sku;
    private String name;
    private Location location;
    public enum Unit {PIECE, BOX, KG};
    private Unit unit;
    private int stock;

    public Product(String sku, String name, Location location, Unit unit, int stock) {
        this.sku      = sku;
        this.name     = name;
        this.location = location;
        this.unit = unit;
        this.stock    = stock;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public Location getLocation() {
        return location;
    }

    public int getStock() {
        return stock;
    }

    public int reserve(int requested){
        if (this.stock >= requested) {
            this.stock -= requested;
            return  requested;
        } else {
            int reserve = this.stock;
            this.stock = 0;
            return  reserve;
        }
    }

}
