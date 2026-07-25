package ir.maktabsharif.warehouse.util;

import java.util.function.Function;

public abstract class Rule {
    public static void check(boolean condition,
                             Function<String, ? extends RuntimeException> exceptionFunction,
                             String message) {
        if (condition) throw exceptionFunction.apply(message);
    }
}
