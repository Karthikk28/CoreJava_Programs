package Oops;
interface DiscountStrategy {
    double applyDiscount(double price);
}

class FlatDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price - 200;
    }
}

class PercentageDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.85;
    }
}

class SeasonalDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price * 0.70;
    }
}

class BuyOneGetOneDiscount implements DiscountStrategy {
    public double applyDiscount(double price) {
        return price / 2;
    }
}

class DiscountCalculator {

    private DiscountStrategy strategy;

    public DiscountCalculator(DiscountStrategy strategy) {
        this.strategy = strategy;
    }

    public double getFinalAmount(double price) {
        return strategy.applyDiscount(price);
    }
}

class DiscountPicker {

    public static DiscountStrategy pick(String code) {

        if (code == null) return new FlatDiscount();

        switch (code.toLowerCase()) {

            case "flat200":
                return new FlatDiscount();

            case "15off":
                return new PercentageDiscount();

            case "season3":
                return new SeasonalDiscount();

            case "bogo":
                return new BuyOneGetOneDiscount();

            default:
                return new FlatDiscount();
        }
    }
}

public class DiscountTypes {

    public static void main(String[] args) {

        double cartAmount = 1200;

        String coupon = "season3";
        DiscountStrategy strategy = DiscountPicker.pick(coupon);

        DiscountCalculator calculator = new DiscountCalculator(strategy);

        double finalPrice = calculator.getFinalAmount(cartAmount);

        System.out.println("Cart Amount: " + cartAmount);
        System.out.println("Applied Coupon: " + coupon);
        System.out.println("Final Price: " + finalPrice);
    }
}
