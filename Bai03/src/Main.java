/* 
class Vehicle {
    protected String plate;
    protected String brand;
    protected double fuelLevel;    // Chỉ xe chạy xăng mới dùng
    protected int batteryPercent;  // Chỉ xe điện mới dùng
}

class MotorBike extends Vehicle {
    public String getInfo() {
        return "Xe máy [" + plate + "] - " + brand;
    }
    public void refuel(double liters) { fuelLevel += liters; }
}

class Car extends Vehicle {
    public String getInfo() {
        return "Ô tô [" + plate + "] - " + brand;
    }
    public void refuel(double liters) { fuelLevel += liters; }
}

class ElectricCar extends Vehicle {
    public String getInfo() {
        return "Xe điện [" + plate + "] - " + brand;
    }
    public void charge(int percent) { batteryPercent += percent; }
} 
*/
/* Vấn đề:  - Lớp cha có các biến fuelLevel và batteryPercent mà các lớp con có thể không dùng tới
            - getInfo() dùng nhiều lần lặp nhau -> khó mở rộng (extension)
   Giải pháp: - Kéo biến xuống lớp con
              - Kéo getInfo() lên lớp cha
*/

abstract class Vehicle {
    protected String plate;
    protected String brand;

    public Vehicle(String plate, String brand) {
        this.plate = plate;
        this.brand = brand;
    }

    public String getInfo() {
        return getVehicleType() + " [" + plate + "] - " + brand;
    }

    protected abstract String getVehicleType();
}
class MotorBike extends Vehicle {
    private double fuelLevel;

    public MotorBike(String plate, String brand, double fuelLevel) {
        super(plate, brand);
        this.fuelLevel = fuelLevel;
    }

    @Override
    protected String getVehicleType() {
        return "Xe may";
    }

    public void refuel(double liters) {
        this.fuelLevel += liters;
    }
}

class Car extends Vehicle {
    private double fuelLevel;

    public Car(String plate, String brand, double fuelLevel) {
        super(plate, brand);
        this.fuelLevel = fuelLevel;
    }

    @Override
    protected String getVehicleType() {
        return "O to";
    }

    public void refuel(double liters) {
        this.fuelLevel += liters;
    }
}

class ElectricCar extends Vehicle {
    private int batteryPercent;

    public ElectricCar(String plate, String brand, int batteryPercent) {
        super(plate, brand);
        this.batteryPercent = batteryPercent;
    }

    @Override
    protected String getVehicleType() {
        return "Xe dien";
    }

    public void charge(int percent) {
        this.batteryPercent += percent;
    }
}
public class Main {
    public static void main(String[] args) {
        Vehicle bike = new MotorBike("29A1-123.45", "Honda", 2);
        Vehicle car = new Car("30G-567.89", "Toyota", 2.5);
        Vehicle eCar = new ElectricCar("51H-999.99", "VinFast", 100);

        System.out.println(bike.getInfo());
        System.out.println(car.getInfo());
        System.out.println(eCar.getInfo());
    }
}