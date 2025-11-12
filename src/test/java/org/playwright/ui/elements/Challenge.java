package org.playwright.ui.elements;

import java.util.Scanner;

public class Challenge {

    public static void main(String[] args) {
        checkOddNumber();

    }

    public static void checkOddNumber() {
        System.out.println("Enter a number with 3 digits: ");
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int countOdd = 0;
        if (String.valueOf(number).length() != 3) {
            System.out.println("Wrong number, the number number is not 3 digits!");
        } else {
            int[] digits = Integer.toString(number).chars()
                    .map(c -> c - '0')
                    .toArray();
            for (int n : digits) {
                if (n % 2 == 1) {
                    countOdd++;
                }
            }
        }
        System.out.println("The number contains " + countOdd + " odd digits.");
    }
}
