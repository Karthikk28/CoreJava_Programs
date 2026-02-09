package Oops;

class ServiceReport {
    int issueCount;

    ServiceReport(int issueCount) {
        this.issueCount = issueCount;
    }
}

abstract class Vehicle {
    String regno;
    ServiceReport report;

    Vehicle(String regno, ServiceReport report) {
        this.regno = regno;
        this.report = report;
    }

    abstract double serviceCost();
}

class Car extends Vehicle {

    Car(String regno, ServiceReport report) {
        super(regno, report);
    }

    @Override
    double serviceCost() {
        double base = 700;
        double perIssue = 150;
        return base + (report.issueCount * perIssue);
    }
}

class Bike extends Vehicle {

    Bike(String regno, ServiceReport report) {
        super(regno, report);
    }

    @Override
    double serviceCost() {
        double base = 250;
        double perIssue = 80;
        return base + (report.issueCount * perIssue);
    }
}

class Truck extends Vehicle {

    Truck(String regno, ServiceReport report) {
        super(regno, report);
    }

    @Override
    double serviceCost() {
        double base = 1500;
        double perIssue = 400;
        return base + (report.issueCount * perIssue);
    }
}
class Auto extends Vehicle {

    Auto(String regno, ServiceReport report) {
        super(regno, report);
    }

    @Override
    double serviceCost() {
        double base = 500;
        double perIssue = 100;
        return base + (report.issueCount * perIssue);
    }
}

class Service {

    void showBill(Vehicle v) {
        System.out.println("SERVICE BILL");
        System.out.println("Vehicle No : " + v.regno);
        System.out.println("Total Amount : ₹" + v.serviceCost());
    }
}

public class ServiceManager {

    public static void main(String[] args) {

        Vehicle c = new Car("AP03 AB 1234", new ServiceReport(9));
        Vehicle b = new Bike("AP03 CD 5678", new ServiceReport(4));
        Vehicle t = new Truck("AP03 EF 9999", new ServiceReport(5));
        Vehicle A = new Truck("AP03 EF 9988", new ServiceReport(90));

        Service sm = new Service();

        sm.showBill(c);
        sm.showBill(b);
        sm.showBill(t);
        sm.showBill(A);
    }
}
