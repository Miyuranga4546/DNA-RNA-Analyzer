package model;

public class GenomicSample {
    
    // Basic details about the sample
    private String sampleId;
    private String organism;
    
    // Demonstrates Object Composition - a sample HAS A Sequence.
    // Notice we use the parent 'Sequence' here instead of 'DNASequence'. 
    // This allows a sample to hold EITHER DNA or RNA!
    private Sequence sequenceData; 

    // Constructor
    public GenomicSample(String sampleId, String organism, Sequence sequenceData) {
        this.sampleId = sampleId;
        this.organism = organism;
        this.sequenceData = sequenceData;
    }

    // --- Getters ---
    
    public String getSampleId() {
        return sampleId;
    }

    public String getOrganism() {
        return organism;
    }

    public Sequence getSequenceData() {
        return sequenceData;
    }
}