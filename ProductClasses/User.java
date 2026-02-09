package ProductClasses;

public class User {
    int id;
    String name;
    Cart cart;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.cart = new Cart();
    }
}

