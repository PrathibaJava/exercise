package com.exercise.rle;

public class RunLengthEncoder {

    public static String encode(char[] input) {
        if (input == null || input.length == 0) {
            return "";
        }

        StringBuilder encoded = new StringBuilder();
        int count = 1;

        for (int i = 1; i < input.length; i++) {
            if (input[i] == input[i - 1]) {
                count++;
            } else {
                encoded.append(input[i - 1]).append(count);
                count = 1; // reset count for new character
            }
        }

        // Append the last character group
        encoded.append(input[input.length - 1]).append(count);

        return encoded.toString();
    }

    // For demonstration purposes
    public static void main(String[] args) {
        char[] input1 = "aaaabbbccc".toCharArray();
        char[] input2 = "abbbcdddd".toCharArray();

        System.out.println("Encoded output 1: " + encode(input1)); // Expected: a4b3c3
        System.out.println("Encoded output 2: " + encode(input2)); // Expected: a1b3c1d4
    }
}