import burger.lib.*;
public class DeluxeBurger extends Burger implements ExtraFeatures {
    private String extraToppings;
    private boolean withDrink;

    public DeluxeBurger(String burgerType, double price) throws InvalidBurgerTypeException, InvalidPriceException {
        super(burgerType, price);
        this.extraToppings = "";
        this.withDrink = false;
    }

    @Override
    public void addExtraToppings(String toppings) {
        this.extraToppings = toppings;
    }

    @Override
    public void includeDrink(boolean withDrink) {
        this.withDrink = withDrink;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Extra Toppings: " + (extraToppings.isEmpty() ? "None" : extraToppings));
        System.out.println("Drink Included: " + (withDrink ? "Yes" : "No"));
    }
}