package model;

import java.util.HashMap;
import java.util.Map;

public class RNASequence extends Sequence {

    // Advanced Feature: A complete Hash Map dictionary of all 64 biological codons
    private static final Map<String, String> CODON_DICTIONARY = new HashMap<>();

    // A static block initializes the dictionary once when the program starts
    static {
        // Phenylalanine and Leucine
        CODON_DICTIONARY.put("UUU", "Phe"); CODON_DICTIONARY.put("UUC", "Phe");
        CODON_DICTIONARY.put("UUA", "Leu"); CODON_DICTIONARY.put("UUG", "Leu");
        CODON_DICTIONARY.put("CUU", "Leu"); CODON_DICTIONARY.put("CUC", "Leu");
        CODON_DICTIONARY.put("CUA", "Leu"); CODON_DICTIONARY.put("CUG", "Leu");
        // Isoleucine and Methionine (Start)
        CODON_DICTIONARY.put("AUU", "Ile"); CODON_DICTIONARY.put("AUC", "Ile"); CODON_DICTIONARY.put("AUA", "Ile");
        CODON_DICTIONARY.put("AUG", "Met(Start)");
        // Valine
        CODON_DICTIONARY.put("GUU", "Val"); CODON_DICTIONARY.put("GUC", "Val");
        CODON_DICTIONARY.put("GUA", "Val"); CODON_DICTIONARY.put("GUG", "Val");
        // Serine
        CODON_DICTIONARY.put("UCU", "Ser"); CODON_DICTIONARY.put("UCC", "Ser");
        CODON_DICTIONARY.put("UCA", "Ser"); CODON_DICTIONARY.put("UCG", "Ser");
        CODON_DICTIONARY.put("AGU", "Ser"); CODON_DICTIONARY.put("AGC", "Ser");
        // Proline
        CODON_DICTIONARY.put("CCU", "Pro"); CODON_DICTIONARY.put("CCC", "Pro");
        CODON_DICTIONARY.put("CCA", "Pro"); CODON_DICTIONARY.put("CCG", "Pro");
        // Threonine
        CODON_DICTIONARY.put("ACU", "Thr"); CODON_DICTIONARY.put("ACC", "Thr");
        CODON_DICTIONARY.put("ACA", "Thr"); CODON_DICTIONARY.put("ACG", "Thr");
        // Alanine
        CODON_DICTIONARY.put("GCU", "Ala"); CODON_DICTIONARY.put("GCC", "Ala");
        CODON_DICTIONARY.put("GCA", "Ala"); CODON_DICTIONARY.put("GCG", "Ala");
        // Tyrosine and Stop Codons
        CODON_DICTIONARY.put("UAU", "Tyr"); CODON_DICTIONARY.put("UAC", "Tyr");
        CODON_DICTIONARY.put("UAA", "STOP"); CODON_DICTIONARY.put("UAG", "STOP"); CODON_DICTIONARY.put("UGA", "STOP");
        // Histidine and Glutamine
        CODON_DICTIONARY.put("CAU", "His"); CODON_DICTIONARY.put("CAC", "His");
        CODON_DICTIONARY.put("CAA", "Gln"); CODON_DICTIONARY.put("CAG", "Gln");
        // Asparagine and Lysine
        CODON_DICTIONARY.put("AAU", "Asn"); CODON_DICTIONARY.put("AAC", "Asn");
        CODON_DICTIONARY.put("AAA", "Lys"); CODON_DICTIONARY.put("AAG", "Lys");
        // Aspartic Acid and Glutamic Acid
        CODON_DICTIONARY.put("GAU", "Asp"); CODON_DICTIONARY.put("GAC", "Asp");
        CODON_DICTIONARY.put("GAA", "Glu"); CODON_DICTIONARY.put("GAG", "Glu");
        // Cysteine, Tryptophan, Arginine, Glycine
        CODON_DICTIONARY.put("UGU", "Cys"); CODON_DICTIONARY.put("UGC", "Cys");
        CODON_DICTIONARY.put("UGG", "Trp");
        CODON_DICTIONARY.put("CGU", "Arg"); CODON_DICTIONARY.put("CGC", "Arg");
        CODON_DICTIONARY.put("CGA", "Arg"); CODON_DICTIONARY.put("CGG", "Arg");
        CODON_DICTIONARY.put("AGA", "Arg"); CODON_DICTIONARY.put("AGG", "Arg");
        CODON_DICTIONARY.put("GGU", "Gly"); CODON_DICTIONARY.put("GGC", "Gly");
        CODON_DICTIONARY.put("GGA", "Gly"); CODON_DICTIONARY.put("GGG", "Gly");
    }

    public RNASequence(String rawData) {
        super(rawData);
    }

    @Override
    public boolean validateSequence() throws InvalidNucleotideException {
        if (!rawData.matches("^[AUCG]+$")) {
            throw new InvalidNucleotideException("Invalid RNA characters detected. Expected only A, U, C, G.");
        }
        return true;
    }

    // Feature: Advanced Translation to Protein using the 64-Codon Map
    public String translateToProtein() {
        StringBuilder proteinChain = new StringBuilder();
        
        for (int i = 0; i < length - 2; i += 3) {
            String codon = rawData.substring(i, i + 3);
            
            // Look up the exact amino acid in our dictionary. If it's missing somehow, output "?"
            String aminoAcid = CODON_DICTIONARY.getOrDefault(codon, "?");
            
            proteinChain.append(aminoAcid);
            
            if (aminoAcid.equals("STOP")) {
                return proteinChain.toString(); // Halt sequence mapping immediately upon reaching a Stop codon
            }
            
            proteinChain.append("-"); // Add connector between amino acids
        }
        
        // Clean up the trailing dash
        if (proteinChain.length() > 0 && proteinChain.charAt(proteinChain.length() - 1) == '-') {
            proteinChain.setLength(proteinChain.length() - 1);
        }
        
        return proteinChain.toString().isEmpty() ? "No valid codons found" : proteinChain.toString();
    }
}