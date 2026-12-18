package com.example.automaton;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        TestAutomaton automaton = new TestAutomaton();

        String[] samples = {
                "abcTESTabc",
                "abcTES",
                "TTEST",
                "TETEST",
                "hello"
        };
        System.out.println("=== Приклади роботи скінченого автомата ===");
        for (String sample : samples) {
            System.out.printf("\"%s\" -> %s%n", sample, automaton.process(sample));
        }

        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.print("\nВведіть свій рядок для перевірки: ");
        if (scanner.hasNextLine()) {
            String userInput = scanner.nextLine();
            State result = automaton.process(userInput);
            System.out.printf("\"%s\" -> %s%n", userInput, result);
        }
    }
}
