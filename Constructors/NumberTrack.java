package Constructors;

class Order {
    int orderId;
    String customerName;
    static int orderCount = 0;
    
    Order(String customerName) {
        this.customerName = customerName;
        orderId = ++orderCount; 
        System.out.println("Order created for: " + customerName + " Order ID: " + orderId);
    }

    static void displayTotalOrders() {
        System.out.println("Total Orders Created: " + orderCount);
    }
}

public class NumberTrack {
    public static void main(String[] args) {
       
        Order o1 = new Order("Karthik");
        Order o2 = new Order("Lokesh");
        Order o3 = new Order("kiran");
        Order o4 = new Order("krishna");

        Order.displayTotalOrders();
    }
}

