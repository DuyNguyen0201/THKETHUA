package sanpham;

public class ElectronicProduct extends Product {
    private String IMEI;
    private int warrantyPeriod;

    public ElectronicProduct(String id, String name, double price, String IMEI, int warrantyPeriod) {
        super(id, name, price);
        this.IMEI = IMEI;
        this.warrantyPeriod = warrantyPeriod;
    }

    @Override
    public String getInfo() {
        return "Điện tử: " + name + " | IMEI: " + IMEI + " | BH: " + warrantyPeriod + " tháng | Giá: " + price;
    }
}
