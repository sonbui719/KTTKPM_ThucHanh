// Bai2_StrategyPattern.java
package Buoi3;

interface TaxStrategy {
    double calculateTax(double price);
    String getTaxName();
}

class VATTax implements TaxStrategy {
    @Override
    public double calculateTax(double price) {
        return price * 0.10; // 10%
    }

    @Override
    public String getTaxName() {
        return "Thuế VAT 10%";
    }
}

class ExciseTax implements TaxStrategy {
    @Override
    public double calculateTax(double price) {
        return price * 0.15; // 15%
    }

    @Override
    public String getTaxName() {
        return "Thuế tiêu thụ 15%";
    }
}

class ImportTax implements TaxStrategy {
    @Override
    public double calculateTax(double price) {
        return price * 0.20; // 20%
    }

    @Override
    public String getTaxName() {
        return "Thuế hàng nhập khẩu 20%";
    }
}

class Product {
    private String name;
    private double price;
    private TaxStrategy taxStrategy;

    public Product(String name, double price, TaxStrategy taxStrategy) {
        this.name = name;
        this.price = price;
        this.taxStrategy = taxStrategy;
    }

    public void setTaxStrategy(TaxStrategy taxStrategy) {
        this.taxStrategy = taxStrategy;
    }

    public void printInvoice() {
        double tax = taxStrategy.calculateTax(price);
        double total = price + tax;

        System.out.println("Sản phẩm: " + name);
        System.out.println("Giá gốc: " + price);
        System.out.println("Loại thuế: " + taxStrategy.getTaxName());
        System.out.println("Tiền thuế: " + tax);
        System.out.println("Tổng tiền: " + total);
        System.out.println("---------------------------");
    }
}

public class Bai2_StrategyPattern {
    public static void main(String[] args) {
        Product p1 = new Product("Sữa", 100000, new VATTax());
        Product p2 = new Product("Rượu", 200000, new ExciseTax());
        Product p3 = new Product("Điện thoại nhập khẩu", 10000000, new ImportTax());

        p1.printInvoice();
        p2.printInvoice();
        p3.printInvoice();

        System.out.println("=== Thay đổi chiến lược tính thuế ===");
        p1.setTaxStrategy(new ImportTax());
        p1.printInvoice();
    }
}