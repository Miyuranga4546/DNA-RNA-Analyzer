package model;

// The abstract parent blueprint
public abstract class Sequence {
    protected String rawData;
    protected int length;

    public Sequence(String rawData) {
        this.rawData = rawData.toUpperCase(); // Ensure uniformity
        this.length = this.rawData.length();
    }

    // Demonstrates Polymorphism - child classes MUST implement this
    public abstract boolean validateSequence() throws InvalidNucleotideException;

    public String getRawData() {
        return rawData;
    }

    public int getLength() {
        return length;
    }
}