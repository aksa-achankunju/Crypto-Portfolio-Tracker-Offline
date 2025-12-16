package exception;

public class SymbolNotFoundException extends Exception {

    public SymbolNotFoundException(String symbol) {
        super("Symbol not found: " + symbol);
    }
}
