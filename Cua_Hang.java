import java.util.*;

// ------------------ Product ------------------
abstract class Product {
    protected String id;
    protected String name;
    protected double price;

    public Product(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    private String imei;
    private int warrantyMonths;

    public ElectronicProduct(String id, String name, double price, String imei, int warrantyMonths) {
        super(id, name, price);
        this.imei = imei;
        this.warrantyMonths = warrantyMonths;
    }
}

class FoodProduct extends Product {
    private String expiryDate;

    public FoodProduct(String id, String name, double price, String expiryDate) {
        super(id, name, price);
        this.expiryDate = expiryDate;
    }
}

// ------------------ PaymentMethod ------------------
interface PaymentMethod {
    void pay(double amount, String customerName);
}

class CashPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName +
                ". Tổng tiền: " + amount +
                ". Thanh toán tiền mặt thành công.");
    }
}

class CreditCardPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName +
                ". Tổng tiền: " + amount +
                ". Thanh toán bằng thẻ tín dụng thành công.");
    }
}

class MomoPayment implements PaymentMethod {
    @Override
    public void pay(double amount, String customerName) {
        System.out.println("Khách hàng: " + customerName +
                ". Tổng tiền: " + amount +
                ". Thanh toán qua ví Momo thành công.");
    }
}

// ------------------ Order ------------------
class Order {
    private String customerName;
    private List<Product> productList = new ArrayList<>();
    private PaymentMethod paymentMethod;

    public Order(String customerName) {
        this.customerName = customerName;
    }

    public void addProduct(Product p) {
        productList.add(p);
    }

    public void setPaymentMethod(PaymentMethod method) {
        this.paymentMethod = method;
    }

    public double calcTotal() {
        double total = 0;
        for (Product p : productList) {
            total += p.getPrice();
        }
        return total;
    }

    public void checkout() {
        double total = calcTotal();
        if (paymentMethod == null) {
            System.out.println("Chưa chọn phương thức thanh toán!");
        } else {
            paymentMethod.pay(total, customerName);
        }
    }
}

// ------------------ Main ------------------
public class Cua_Hang {
    public static void main(String[] args) {
        Product p1 = new ElectronicProduct("E01", "Điện thoại", 5000000, "IMEI12345", 12);
        Product p2 = new FoodProduct("F01", "Bánh kẹo", 50000, "2025-12-31");

        Order order1 = new Order("Nguyễn Văn A");
        order1.addProduct(p1);
        order1.addProduct(p2);
        order1.setPaymentMethod(new CashPayment());
        order1.checkout();

        System.out.println("----");

        Order order2 = new Order("Nguyễn Văn B");
        order2.addProduct(new FoodProduct("F02", "Sữa", 200000, "2026-01-01"));
        order2.setPaymentMethod(new CreditCardPayment());
        order2.checkout();
    }
}
