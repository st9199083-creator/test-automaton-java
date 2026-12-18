package com.example.automaton;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class TestAutomatonTest {

    private final TestAutomaton automaton = new TestAutomaton();

    @ParameterizedTest(name = "input=\"{0}\" -> S")
    @NullAndEmptySource
    void testNullAndEmptyReturnInitialState(String input) {
        Assertions.assertEquals(State.S, automaton.process(input));
    }

    @ParameterizedTest(name = "\"{0}\" -> {1}")
    @CsvSource({
            "abcTESTabc, F",
            "TEST, F",
            "123TEST, F",
            "TEST123, F",
            "TESTTEST, F",
            "abcTES, THREE",
            "TES, THREE",
            "abcTE, TWO",
            "TE, TWO",
            "abcT, ONE",
            "T, ONE",
            "abc, S",
            "test, S",
            "TESA, S",
            "TA, S",
            "TEA, S"
    })
    void testStandardCases(String input, State expectedState) {
        Assertions.assertEquals(expectedState, automaton.process(input));
    }

    @ParameterizedTest(name = "Star case 3* \"{0}\" -> {1}")
    @CsvSource({
            "TTEST, F",
            "abTTESTcd, F",
            "TTTEST, F",
            "TETEST, F",
            "abTETESTcd, F",
            "TETETEST, F",
            "TT, ONE",
            "TET, ONE",
            "TETE, TWO",
            "TETES, THREE"
    })
    void testOverlappingPrefixCases(String input, State expectedState) {
        Assertions.assertEquals(expectedState, automaton.process(input));
    }
}
