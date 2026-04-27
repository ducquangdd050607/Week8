/* 
class Order {
    private String type; // "STANDARD", "EXPRESS", "FRAGILE"
    private double weight;
    private double distance;

    public Order(String type, double weight, double distance) {
        this.type = type; this.weight = weight; this.distance = distance;
    }

    public double getDeliveryFee() {
        if (type.equals("STANDARD")) {
            return weight * 3000 + distance * 500;
        } else if (type.equals("EXPRESS")) {
            return (weight * 3000 + distance * 500) * 1.5;
        } else if (type.equals("FRAGILE")) {
            return weight * 5000 + distance * 700 + 20000;
        }
        throw new IllegalArgumentException("Loại đơn hàng không hợp lệ: " + type);
    }

    public String getLabel() {
        if (type.equals("STANDARD")) return "[THƯỜNG]";
        if (type.equals("EXPRESS"))  return "[HỎA TỐC]";
        if (type.equals("FRAGILE"))  return "[HÀNG DỄ VỠ]";
        return "[KHÔNG XÁC ĐỊNH]";
    }
} 
*/

import java.util.ArrayList;
import java.util.List;

abstract class Order {
    protected double weight;
    protected double distance;

    public Order(double weight, double distance) {
        this.weight = weight;
        this.distance = distance;
    }

    public abstract double getDeliveryFee();
    public abstract String getLabel();
}

class StandardOrder extends Order {
    public StandardOrder(double weight, double distance) { super(weight, distance); }

    @Override
    public double getDeliveryFee() { return weight * 3000 + distance * 500; }

    @Override
    public String getLabel() { return "[Thuong]"; }
}

class ExpressOrder extends Order {
    public ExpressOrder(double weight, double distance) { super(weight, distance); }

    @Override
    public double getDeliveryFee() { return (weight * 3000 + distance * 500) * 1.5; }

    @Override
    public String getLabel() { return "[Hoa toc]"; }
}

class FragileOrder extends Order {
    public FragileOrder(double weight, double distance) { super(weight, distance); }

    @Override
    public double getDeliveryFee() { return weight * 5000 + distance * 700 + 20000; }

    @Override
    public String getLabel() { return "[Hang de vo]"; }
}

public class Main {
    public static void main(String[] args) {
        List<Order> orders = new ArrayList<>();
        
        orders.add(new StandardOrder(2.5, 10));
        orders.add(new ExpressOrder(1.0, 50));
        orders.add(new FragileOrder(0.5, 5));
        orders.add(new StandardOrder(5.0, 20));

        for (Order order : orders) {
            System.out.println(order.getLabel() + " - Phi giao hang: " + order.getDeliveryFee() + " VND");
        }
    }
}