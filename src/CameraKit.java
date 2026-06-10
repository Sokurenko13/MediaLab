public class CameraKit extends Equipment {
    private int lensCount;
    private boolean hasTripod;
    public CameraKit(String id, String name, double baseDailyPrice, boolean available, int lensCount, boolean hasTripod) {
        super(id, name, baseDailyPrice, available);
        this.lensCount = lensCount;
        this.hasTripod = hasTripod;
    }
    public int getLensCount() {
        return lensCount;
    }
    public boolean hasTripod() {
        return hasTripod;
    }
    @Override
    public double calculateDailyPrice() {
        double price = getBaseDailyPrice();
        price += lensCount * 10;
        if (hasTripod) {
            price += 15;
        }
        return price;
    }
    @Override
    public String getDetails() {
        return lensCount + " lenses, tripod: " + hasTripod;
    }
    @Override
    public String getDisplayText() {
        return getId() + " | " + getName() + " | CameraKit | " + calculateDailyPrice() + " PLN | " + (isAvailable() ? "Available" : "Not available");
    }
}
