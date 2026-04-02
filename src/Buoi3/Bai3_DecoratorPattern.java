// Bai3_DecoratorPattern.java
package Buoi3;

interface Payment {
    double pay(double amount);
    String getDescription();
}

class CreditCardPayment implements Payment {
    @Override
    public double pay(double amount) {
        System.out.println("Thanh toán bằng Thẻ tín dụng: " + amount);
        return amount;
    }

    @Override
    public String getDescription() {
        return "Thanh toán bằng Thẻ tín dụng";
    }
}

class PayPalPayment implements Payment {
    @Override
    public double pay(double amount) {
        System.out.println("Thanh toán bằng PayPal: " + amount);
        return amount;
    }

    @Override
    public String getDescription() {
        return "Thanh toán bằng PayPal";
    }
}

abstract class PaymentDecorator implements Payment {
    protected Payment payment;

    public PaymentDecorator(Payment payment) {
        this.payment = payment;
    }

    @Override
    public double pay(double amount) {
        return payment.pay(amount);
    }

    @Override
    public String getDescription() {
        return payment.getDescription();
    }
}

class ProcessingFeeDecorator extends PaymentDecorator {
    private double fee;

    public ProcessingFeeDecorator(Payment payment, double fee) {
        super(payment);
        this.fee = fee;
    }

    @Override
    public double pay(double amount) {
        System.out.println("Cộng phí xử lý: " + fee);
        amount += fee;
        return payment.pay(amount);
    }

    @Override
    public String getDescription() {
        return payment.getDescription() + " + Phí xử lý";
    }
}

class DiscountDecorator extends PaymentDecorator {
    private double discount;

    public DiscountDecorator(Payment payment, double discount) {
        super(payment);
        this.discount = discount;
    }

    @Override
    public double pay(double amount) {
        System.out.println("Áp dụng mã giảm giá: -" + discount);
        amount -= discount;
        if (amount < 0) {
            amount = 0;
        }
        return payment.pay(amount);
    }

    @Override
    public String getDescription() {
        return payment.getDescription() + " + Mã giảm giá";
    }
}

public class Bai3_DecoratorPattern {
    public static void main(String[] args) {
        double amount = 500000;

        System.out.println("=== Thanh toán cơ bản ===");
        Payment p1 = new CreditCardPayment();
        System.out.println("Mô tả: " + p1.getDescription());
        p1.pay(amount);

        System.out.println("\n=== Thanh toán có phí xử lý ===");
        Payment p2 = new ProcessingFeeDecorator(new PayPalPayment(), 10000);
        System.out.println("Mô tả: " + p2.getDescription());
        p2.pay(amount);

        System.out.println("\n=== Thanh toán có giảm giá + phí xử lý ===");
        Payment p3 = new ProcessingFeeDecorator(
                new DiscountDecorator(new CreditCardPayment(), 50000),
                15000
        );
        System.out.println("Mô tả: " + p3.getDescription());
        p3.pay(amount);
    }
}