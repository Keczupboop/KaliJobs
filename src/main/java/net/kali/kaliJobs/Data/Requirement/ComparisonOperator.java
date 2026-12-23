package net.kali.kaliJobs.Data.Requirement;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public enum ComparisonOperator {
    EQUALS("==") {
        @Override
        public boolean test(int a, int b) { return a == b; }
    },
    NOT_EQUALS("!=") {
        @Override
        public boolean test(int a, int b) { return a != b; }
    },
    LESS("<") {
        @Override
        public boolean test(int a, int b) { return a < b; }
    },
    GREATER(">") {
        @Override
        public boolean test(int a, int b) { return a > b; }
    },
    LESS_OR_EQUALS("<=") {
        @Override
        public boolean test(int a, int b) { return a <= b; }
    },
    GREATER_OR_EQUALS(">=") {
        @Override
        public boolean test(int a, int b) { return a >= b; }
    };

    private final String symbol;

    private static final Map<String, ComparisonOperator> BY_SYMBOL = Stream.of(values())
            .collect(Collectors.toUnmodifiableMap(op -> op.symbol, Function.identity()));

    ComparisonOperator(String symbol) {
        this.symbol = symbol;
    }

    public abstract boolean test(int a, int b);

    public static ComparisonOperator fromString(String text) {
        if (text == null) return null;
        return BY_SYMBOL.get(text.trim());
    }
}
