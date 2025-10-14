package sanpham;

public class FoodProduct extends Product {
    private String expiryDate;

    public FoodProduct(String id, String name, double price, String expiryDate) {
        super(id, name, price);
        this.expiryDate = expiryDate;
    }

    @Override
    public String getInfo() {
        return "Thực phẩm: " + name + " | HSD: " + expiryDate + " | Giá: " + price;
    }
}
