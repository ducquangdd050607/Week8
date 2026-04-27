/* 
import java.util.ArrayList;
import java.util.List;

class Vehicle {
    static final int CAR = 0;
    static final int BIKE = 1;
    static final int TRUCK = 2;

    private final String plate;
    private final int type;

    public Vehicle(String plate, int type) {
        this.plate = plate;
        this.type = type;
    }
    public String getPlate() { return plate; }
    public int getType() { return type; }
}

class ParkingTicket {
    private final Vehicle vehicle;
    private final int hours;

    public ParkingTicket(Vehicle vehicle, int hours) {
        this.vehicle = vehicle;
        this.hours = hours;
    }
    public Vehicle getVehicle() { return vehicle; }
    public int getHours() { return hours; }
}

class ParkingCustomer {
    private final String name;
    private final List<ParkingTicket> tickets = new ArrayList<>();

    public ParkingCustomer(String name) {
        this.name = name;
    }
    public void addTicket(ParkingTicket ticket) {
        tickets.add(ticket);
    }

    public String receipt() {
        double totalFee = 0;
        int bonusPoints = 0;
        String result = "Parking Receipt for " + name + "\n";

        for (ParkingTicket each : tickets) {
            double thisFee = 0;

            // calculate fee per ticket
            switch (each.getVehicle().getType()) {
                case Vehicle.CAR:
                    thisFee += 10;
                    if (each.getHours() > 2) {
                        thisFee += (each.getHours() - 2) * 3;
                    }
                    break;
                case Vehicle.BIKE:
                    thisFee += 5;
                    if (each.getHours() > 3) {
                        thisFee += (each.getHours() - 3) * 2;
                    }
                    break;
                case Vehicle.TRUCK:
                    thisFee += 15 + each.getHours() * 4;
                    break;
            }

            totalFee += thisFee;

            // bonus points
            bonusPoints++;
            if (each.getVehicle().getType() == Vehicle.TRUCK && each.getHours() > 5) {
                bonusPoints++;
            }

            result += "\t" + each.getVehicle().getPlate() + "\t" + thisFee + "\n";
        }

        result += "Total fee is " + totalFee + "\n";
        result += "You earned " + bonusPoints + " bonus points";
        return result;
    }
} 
*/

import java.util.ArrayList;
import java.util.List;

// Thay switch-case thành getFee(), và thay if bonusPoints thành getBonusPoints
abstract class Vehicle {
    protected final String plate;

    public Vehicle(String plate) {
        this.plate = plate;
    }

    public String getPlate() {
        return plate;
    }

    public abstract double getFee(int hours);

    // Mặc định mọi xe được 1 điểm thưởng
    public int getBonusPoints(int hours) {
        return 1;
    }
}

class Car extends Vehicle {
    public Car(String plate) { super(plate); }

    @Override
    public double getFee(int hours) {
        double fee = 10;
        if (hours > 2) {
            fee += (hours - 2) * 3;
        }
        return fee;
    }
}

class Bike extends Vehicle {
    public Bike(String plate) { super(plate); }

    @Override
    public double getFee(int hours) {
        double fee = 5;
        if (hours > 3) {
            fee += (hours - 3) * 2;
        }
        return fee;
    }
}

class Truck extends Vehicle {
    public Truck(String plate) { super(plate); }

    @Override
    public double getFee(int hours) {
        return 15 + hours * 4;
    }

    @Override
    public int getBonusPoints(int hours) {
        return (hours > 5) ? 2 : 1; 
    }
}

class ParkingTicket {
    private final Vehicle vehicle;
    private final int hours;

    public ParkingTicket(Vehicle vehicle, int hours) {
        this.vehicle = vehicle;
        this.hours = hours;
    }

    public Vehicle getVehicle() { return vehicle; }
    public int getHours() { return hours; }

    public double getFee() {
        return vehicle.getFee(this.hours);
    }

    public int getBonusPoints() {
        return vehicle.getBonusPoints(this.hours);
    }
}

class ParkingCustomer {
    private final String name;
    private final List<ParkingTicket> tickets = new ArrayList<>();

    public ParkingCustomer(String name) {
        this.name = name;
    }

    public void addTicket(ParkingTicket ticket) {
        tickets.add(ticket);
    }

    // Thay 2 biến tạm (temp) totalFee và bonusPoints thành 2 hàm getTotalFee() và getTotalBonusPoints()
    public double getTotalFee() {
        double total = 0;
        for (ParkingTicket ticket : tickets) {
            total += ticket.getFee();
        }
        return total;
    }
    public int getTotalBonusPoints() {
        int total = 0;
        for (ParkingTicket ticket : tickets) {
            total += ticket.getBonusPoints();
        }
        return total;
    }

    public String receipt() {
        StringBuilder result = new StringBuilder("Parking Receipt for " + name + "\n");

        for (ParkingTicket ticket : tickets) {
            // \t là tab
            result.append("\t").append(ticket.getVehicle().getPlate())
                  .append("\t").append(ticket.getFee()).append("\n");
        }

        result.append("Total fee is ").append(getTotalFee()).append("\n");
        result.append("You earned ").append(getTotalBonusPoints()).append(" bonus points");
        
        return result.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        ParkingCustomer customer = new ParkingCustomer("Duong Dinh Duc Quang");
        
        Vehicle myCar = new Car("29A-12345");
        Vehicle myBike = new Bike("29B1-56789");
        Vehicle myTruck = new Truck("29C-99999");

        customer.addTicket(new ParkingTicket(myCar, 3));
        customer.addTicket(new ParkingTicket(myBike, 2));
        customer.addTicket(new ParkingTicket(myTruck, 6));

        System.out.println(customer.receipt());
    }
}