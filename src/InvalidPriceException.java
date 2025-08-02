public class InvalidPriceException extends BurgerOrderException {
    public InvalidPriceException(String message) {
        super("Invalid price: " + message);
    }
}