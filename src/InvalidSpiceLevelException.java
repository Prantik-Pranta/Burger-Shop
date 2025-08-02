public class InvalidSpiceLevelException extends BurgerOrderException {
    public InvalidSpiceLevelException(String message) {
        super("Invalid spice level: " + message);
    }
}