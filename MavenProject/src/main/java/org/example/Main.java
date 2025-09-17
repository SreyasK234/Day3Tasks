package org.example;

import java.util.List;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Sam", "John", "Sophia", "Robert", "Anita", "David", "Sandra", "Michael", "Amanda");
        List<String> filtered = names.stream().filter(n -> n.startsWith("A") ||
                        n.startsWith("S"))
                .toList();
        System.out.println("Filtered Names: " + filtered);
        Calculator calc = new Calculator();
        System.out.println("Sum: " + calc.add(12, 8));
        System.out.println("Factorial of 5: " + calc.factorial(5));
    }
}


class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
}
