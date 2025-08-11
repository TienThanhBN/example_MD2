package model;

public class GenuinePhone extends Phone {
    private int warrantyTime;
    private String warrantyScope;

    public GenuinePhone(int id, String name, double price, int quantity, String manufacturer, int warrantyTime, String warrantyScope) {
        super(id, name, price, quantity, manufacturer);
        this.warrantyTime = warrantyTime;
        this.warrantyScope = warrantyScope;
    }

    @Override
    public String toCSV() {
        return id + "," + name + "," + price + "," + quantity + "," + manufacturer + "," +
                warrantyTime + "," + warrantyScope + ",,Genuine";
    }

    @Override
    public String toString() {
        return String.format("[CHÍNH HÃNG] ID: %d | Tên: %s | Giá: %.2f | SL: %d | NSX: %s | BH: %d ngày | Phạm vi: %s",
                id, name, price, quantity, manufacturer, warrantyTime, warrantyScope);
    }
}
