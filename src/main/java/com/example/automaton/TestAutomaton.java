package com.example.automaton;

public class TestAutomaton {

    public State process(String input) {
        State current = State.S;
        if (input == null || input.isEmpty()) {
            return current;
        }
        for (int i = 0; i < input.length(); i++) {
            current = nextState(current, input.charAt(i));
        }
        return current;
    }

    public State nextState(State current, char ch) {
        return switch (current) {
            case S -> (ch == 'T') ? State.ONE : State.S;
            case ONE -> switch (ch) {
                case 'E' -> State.TWO;
                // Фікс 3*: повторне 'T' (напр. "TTEST") залишає автомат у стані 1
                case 'T' -> State.ONE;
                default -> State.S;
            };
            case TWO -> switch (ch) {
                case 'S' -> State.THREE;
                // Фікс 3*: 'T' після "TE" (напр. "TETEST") починає нову послідовність з 1
                case 'T' -> State.ONE;
                default -> State.S;
            };
            case THREE -> (ch == 'T') ? State.F : State.S;
            case F -> State.F;
        };
    }
}
