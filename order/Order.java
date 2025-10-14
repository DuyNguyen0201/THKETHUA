package order;

import java.util.*;
import sanpham.*;
import ptthanhtoan.*;

public class Order {
    private String customerName;
    private List<Product> products = new ArrayList<>();
    private PaymentMethod paymentMethod;

    public Order(String customerName) {
        this.customerName = customerName;
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public void setPaymentMethod(PaymentMethod pm) {
        this.paymentMethod = pm;
    }

    public void checkout() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }

        System.out.println("Khách hàng: " + customerName);
        System.out.println("Tổng tiền: " + total);
        if (paymentMethod != null) {
            paymentMethod.pay(total);
        } else {
            System.out.println("Chưa chọn phương thức thanh toán!");
        }
        System.out.println("------------------------------------");
    }
}
