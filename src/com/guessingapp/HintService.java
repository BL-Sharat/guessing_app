package com.guessingapp;

public class HintService {

    public static String generateHint(int target, int hintsUsed) {
        if (hintsUsed == 1) {
            return target % 2 == 0 ? "Hint: Number is EVEN" : "Hint: Number is ODD";
        } else if (hintsUsed == 2) {
            return "Hint: Number is divisible by " + (target % 3 == 0 ? "3" : "not 3");
        }
        return "Hint: Try closer range";
    }
}
