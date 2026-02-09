package Constructors;

class Car {
    String brand;
    String model;
    int year;

   
    Car() {
        this("", "", 0); 
        System.out.println("Default constructor ");
    }

    
    Car(String brand, String model) {
        this(brand, model, 2025); 
        System.out.println("Constructor with 2 parameters");
    }

    
    Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        System.out.println("Constructor with 3 parameters");
    }

    
    void display() {
        System.out.println("Brand: " + brand + ", Model: " + model + ", Year: " + year);
    }

    public static void main(String[] args) {
        System.out.println("--- default constructor ---");
        Car car1 = new Car();
        car1.display();

        System.out.println("--- 2 parameters ---");
        Car car2 = new Car("Toyota", "Camry");
        car2.display();

        System.out.println("--- 3 parameters ----");
        Car car3 = new Car("Tesla", "Model s", 2025);
        car3.display();
    }
}
