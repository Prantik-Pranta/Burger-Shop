
import burger.lib.*;

public class Burger implements Customizable, Discountable {
    private String burgerType;
    private String spiceLevel;
    private String bunType;
    private boolean withCheese;
    private double price;

    public Burger(String burgerType, double price) throws InvalidBurgerTypeException, InvalidPriceException {
        validateBurgerType(burgerType);
        validatePrice(price);
        this.burgerType = burgerType;
        this.price = price;
        this.spiceLevel = "Medium"; // Default value
        this.bunType = "White"; // Default value
        this.withCheese = false; // Default value
    }

    @Override
    public void setSpiceLevel(String spiceLevel) {
        this.spiceLevel = spiceLevel;
    }

    @Override
    public void setBunType(String bunType) {
        this.bunType = bunType;
    }

    @Override
    public void addCheese(boolean withCheese) {
        this.withCheese = withCheese;
    }

    @Override
    public double applyDiscount(double price) {
        // Apply a 10% discount
        return price * 0.9;
    }

    public void displayDetails() {
        System.out.println("=== Burger Details ===");
        System.out.println("Type: " + burgerType);
        System.out.println("Spice Level: " + spiceLevel);
        System.out.println("Bun Type: " + bunType);
        System.out.println("Cheese: " + (withCheese ? "Yes" : "No"));
        System.out.println("Price: $" + String.format("%.2f", price));
    }

    public double getPrice() {
        return price;
    }

    private void validateBurgerType(String burgerType) throws InvalidBurgerTypeException {
        if (burgerType == null || burgerType.isEmpty()) {
            throw new InvalidBurgerTypeException("Burger type cannot be empty.");
        }
    }

    private void validatePrice(double price) throws InvalidPriceException {
        if (price <= 0) {
            throw new InvalidPriceException("Price must be greater than 0.");
        }
    }
}