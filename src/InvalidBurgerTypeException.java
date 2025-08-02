public class InvalidBurgerTypeException extends BurgerOrderException {
    public InvalidBurgerTypeException(String message) {
        super("Invalid burger type: " + message);
    }
}