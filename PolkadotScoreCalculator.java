package com.example.polkadot;

import java.util.Arrays;
import java.util.List;

public class PolkadotScoreCalculator {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                63, 62, 17, 88, 51, 77, 61, 56, 72, 38,
                52, 47, 75, 71, 50, 99, 29, 35, 64, 41,
                1, 101, 87, 23, 92
        );

        int polkadotScore = calculatePolkadotScore(numbers);

        System.out.println("Polkadot Score: " + polkadotScore);
    }

    private static int calculatePolkadotScore(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }

        return (int) numbers.stream()
                .filter(n -> n % 21 == 0)
                .count();
    }
}
