package edu.bsu.cs222;

public class SillyMethods {

    public boolean didGuess42(int number) {
        return number == 42;
    }

    public String countTo(int number) {
        StringBuilder counted = new StringBuilder();
        for(int i = 0; i < number + 1; i++) {
            counted.append(i).append(" ");
        }
        return counted.toString().trim();
    }
}
