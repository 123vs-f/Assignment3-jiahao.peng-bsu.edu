package edu.bsu.cs;

public class SillyMethods {

    public boolean didGuess42(int i) {
        return i == 42;
    }

    public String countTo(int i) {
        StringBuilder builder = new StringBuilder();
        for (int x = 0; x <= i; x++) {
            builder.append(x).append(" ");
        }
        return builder.toString().trim();
    }
}
