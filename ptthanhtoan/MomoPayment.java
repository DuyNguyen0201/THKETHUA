package ptthanhtoan;

public class MomoPayment implements PaymentMethod {
    private String phoneNumber;

    public MomoPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán qua Momo (" + phoneNumber + ") thành công. Số tiền: " + amount);
    }
}
