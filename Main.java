import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<PaymentMethod> payments = new ArrayList<>();

        // Bước 2: tạo 2 object và bỏ vào list
        payments.add(new CashPayment());  // tạo CashPayment
        payments.add(new CardPayment("1234567890123456"));  // tạo CardPayment với cardNumber bất kỳ

        // Bước 3: duyệt list, gọi pay()
        for (PaymentMethod p : payments) {
            p.pay(100000);
        }
    }
}