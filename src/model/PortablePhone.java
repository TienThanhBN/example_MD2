package model;

public class PortablePhone extends Phone {
    private String importCountry;
    private String status;

    public PortablePhone(int id, String name, double price, int quantity, String manufacturer, String importCountry, String status) {
        super(id, name, price, quantity, manufacturer);
        this.importCountry = importCountry;
        this.status = status;
    }

    @Override
    public String toCSV() {
        return id + "," + name + "," + price + "," + quantity + "," + manufacturer + ",,," +
                importCountry + "," + status + ",Portable";
    }

    @Override
    public String toString() {
        return String.format("[XÁCH TAY] ID: %d | Tên: %s | Giá: %.2f | SL: %d | NSX: %s | Quốc gia: %s | Trạng thái: %s",
                id, name, price, quantity, manufacturer, importCountry, status);
    }
}
