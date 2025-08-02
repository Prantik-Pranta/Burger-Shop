public class InvalidBunTypeException extends BurgerOrderException {
    public InvalidBunTypeException(String message) {
        super("Invalid bun type: " + message);
    }
}