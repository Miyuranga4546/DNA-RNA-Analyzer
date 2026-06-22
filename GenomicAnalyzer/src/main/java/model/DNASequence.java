package model;

public class DNASequence extends Sequence {

    // Constructor passes the raw string up to the parent Sequence class
    public DNASequence(String rawData) {
        super(rawData);
    }

    @Override
    public boolean validateSequence() throws InvalidNucleotideException {
        // Logic: Regular expression "^[ATCG]+$" ensures the string MUST only contain A, T, C, or G.
        if (!rawData.matches("^[ATCG]+$")) {
            throw new InvalidNucleotideException("Invalid DNA characters detected. Expected only A, T, C, G.");
        }
        return true; 
    }

    // Feature: Reverse Complement
    public String getReverseComplement() {
        // 1. Reverse the entire sequence first using StringBuilder
        StringBuilder reverseComp = new StringBuilder(this.rawData).reverse();
        
        // 2. Loop through and swap the base pairs
        for (int i = 0; i < reverseComp.length(); i++) {
            char nucleotide = reverseComp.charAt(i);
            switch (nucleotide) {
                case 'A': reverseComp.setCharAt(i, 'T'); break;
                case 'T': reverseComp.setCharAt(i, 'A'); break;
                case 'C': reverseComp.setCharAt(i, 'G'); break;
                case 'G': reverseComp.setCharAt(i, 'C'); break;
            }
        }
        return reverseComp.toString();
    }

    // Feature: Transcribe DNA to RNA
    public String transcribeToRNA() {
        // Logic: Transcription simply replaces Thymine (T) with Uracil (U)
        return this.rawData.replace('T', 'U');
    }
    
    // Feature: Calculate GC Content
    public double calculateGCContent() {
        if (length == 0) return 0.0; // Safety check to prevent dividing by zero
        
        int gcCount = 0;
        // Logic: Count every G and C, then divide by total length
        for (char c : rawData.toCharArray()) {
            if (c == 'G' || c == 'C') {
                gcCount++;
            }
        }
        return ((double) gcCount / length) * 100;
    }
}