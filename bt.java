import java.util.ArrayList;
import java.util.List;

// Lớp public duy nhất, tên file phải là Main.java
public class bt {
    public static void main(String[] args) {
        Product iphone = new ElectronicProduct("IP14", "iPhone 14 Pro", 25000000, "IMEI12345", 12);
        Product banhMi = new FoodProduct("BM01", "Bánh mì ngọt", 20000, "25/12/2025");
        Product laptop = new ElectronicProduct("LT-Dell", "Laptop Dell XPS", 35000000, "IMEI67890", 24);

        System.out.println("--- Đơn hàng 1 ---");
        Order orderA = new Order("Nguyễn Văn A");
        orderA.addProduct(iphone);
        orderA.addProduct(banhMi);

        orderA.setPaymentMethod(new CashPayment());
        orderA.checkout();
        System.out.println("\n---------------------\n");

        System.out.println("--- Đơn hàng 2 ---");
        Order orderB = new Order("Trần Thị B");
        orderB.addProduct(laptop);
        orderB.addProduct(banhMi);
        orderB.addProduct(banhMi);
        
        orderB.setPaymentMethod(new CreditCardPayment());
        orderB.checkout();
        System.out.println("\n---------------------\n");
        
        System.out.println("--- Đơn hàng 3 ---");
        Order orderC = new Order("Lê Văn C");
        orderC.addProduct(laptop);

        orderC.setPaymentMethod(new MomoPayment());
        orderC.checkout();
    }
}

// --- Các lớp và interface phụ trợ ---

class Product {
    private String maSP;
    private String tenSP;
    private double gia;

    public Product(String maSP, String tenSP, double gia) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
    }

    public double getGia() {
        return gia;
    }

    @Override
    public String toString() {
        return "Sản phẩm [Mã=" + maSP + ", Tên=" + tenSP + ", Giá=" + gia + "]";
    }
}

class ElectronicProduct extends Product {
    private String imei;
    private int thoiGianBaoHanh;

    public ElectronicProduct(String maSP, String tenSP, double gia, String imei, int thoiGianBaoHanh) {
        super(maSP, tenSP, gia);
        this.imei = imei;
        this.thoiGianBaoHanh = thoiGianBaoHanh;
    }

    @Override
    public String toString() {
        return super.toString() + " - [IMEI=" + imei + ", Bảo hành=" + thoiGianBaoHanh + " tháng]";
    }
}

class FoodProduct extends Product {
    private String hanSuDung;

    public FoodProduct(String maSP, String tenSP, double gia, String hanSuDung) {
        super(maSP, tenSP, gia);
        this.hanSuDung = hanSuDung;
    }

    @Override
    public String toString() {
        return super.toString() + " - [HSD=" + hanSuDung + "]";
    }
}

interface PaymentMethod {
    void pay(double amount);
}

class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán thành công " + String.format("%,.0f", amount) + " VNĐ bằng tiền mặt.");
    }
}

class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán thành công " + String.format("%,.0f", amount) + " VNĐ bằng thẻ tín dụng.");
    }
}

class MomoPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán thành công " + String.format("%,.0f", amount) + " VNĐ qua ví Momo.");
    }
}

class Order {
    private String customerName;
    private List<Product> productList;
    private PaymentMethod paymentMethod;

    public Order(String customerName) {
        this.customerName = customerName;
        this.productList = new ArrayList<>();
    }

    public void addProduct(Product product) {
        this.productList.add(product);
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public double calculateTotal() {
        double total = 0;
        for (Product product : productList) {
            total += product.getGia();
        }
        return total;
    }

    public void checkout() {
        if (paymentMethod == null) {
            System.out.println("Vui lòng chọn phương thức thanh toán!");
            return;
        }
        double totalAmount = calculateTotal();
        System.out.println("Khách hàng: " + customerName);
        System.out.println("Tổng tiền: " + String.format("%,.0f", totalAmount) + " VNĐ");
        paymentMethod.pay(totalAmount);
    }
}