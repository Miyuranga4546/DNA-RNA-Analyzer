package model;

// The custom exception for Phase 4 Safety Net
public class InvalidNucleotideException extends Exception {
    
    // Constructor that accepts our custom error message
    public InvalidNucleotideException(String message) {
        // Passes the message up to the parent Exception class
        super(message);
    }
}