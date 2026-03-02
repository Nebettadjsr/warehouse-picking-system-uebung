public class Location implements  Comparable<Location> {

    public enum Zone{ A, B, C, D, E}
    private int aisle;
    private int bin;
    private  Zone zone;

    public Location(Zone zone, int aisle, int bin) {
        this.zone = zone;
        this.aisle = aisle;
        this.bin   = bin;
    }

    public Zone getZone() {
        return zone;
    }

    @Override
    public int compareTo(Location o) {
        int zoneCompare = zone.compareTo(o.zone);
        if (zoneCompare != 0) return zoneCompare;

        int aisleCompare = Integer.compare(aisle, o.aisle);
        if (aisleCompare != 0) return aisleCompare;

        return Integer.compare(bin, o.bin);
    }

    @Override
    public String toString() {
        return "Location: %s-%02d-%02d".formatted(zone, aisle, bin);
    }
}
