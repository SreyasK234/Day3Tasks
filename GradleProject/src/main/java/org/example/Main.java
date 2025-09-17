package org.example;

import java.util.HashMap;
import java.util.Map;


public class Main {
    public static void main(String[] args) {
        Map<String, Integer> wordCount = new HashMap<>();
        String sentence = "Gradle build tool makes Java powerful and flexible";
        for (String word : sentence.split(" ")) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
        wordCount.forEach((k, v) -> System.out.println(k + " : " + v));
        AdvancedMath math = new AdvancedMath();
        System.out.println("GCD of 56 and 98: " + math.gcd(56, 98));
        System.out.println("Is 10 prime? " + math.isPrime(10));
    }
}

class AdvancedMath {
    public int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public boolean isPrime(int n) {
        if (n == 1) return false;
        int sN = (int) Math.sqrt(n);
        for(int i = 1; i <= sN; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}