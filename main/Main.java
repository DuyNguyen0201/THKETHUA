package main;

import order.*;
import sanpham.*;
import ptthanhtoan.*;

public class Main {
    public static void main(String[] args) {
        // Tạo danh sách sản phẩm
        
        // Đơn hàng 1 - Thanh toán tiền mặt
        Order o1 = new Order("Nguyễn Văn A");
        o1.addProduct(p1);
        o1.addProduct(p2);
        o1.setPaymentMethod(new CashPayment());
        o1.checkout();

        // Đơn hàng 2 - Thanh toán thẻ tín dụng
        Order o2 = new Order("Nguyễn Văn B");
        o2.addProduct(p3);
        o2.setPaymentMethod(new CreditCardPayment("1234567890123456"));
        o2.checkout();

        // Đơn hàng 3 - Thanh toán Momo
        Order o3 = new Order("Nguyễn Văn C");
        o3.addProduct(p2);
        o3.addProduct(p3);
        o3.setPaymentMethod(new MomoPayment("0905123456"));
        o3.checkout();
    }
}

class ABC {
    // Sản phẩm mẫu
    static Product p1 = new Product("P001", "Sản phẩm 1", 100000);
    static Product p2 = new Product("P002", "Sản phẩm 2",
}
