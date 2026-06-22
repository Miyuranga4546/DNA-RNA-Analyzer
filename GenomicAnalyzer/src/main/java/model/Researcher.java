package model;

public class Researcher {
    
    // Private variables to protect the data (Encapsulation)
    private String researcherId;
    private String name;

    // Constructor to set up the researcher when created
    public Researcher(String researcherId, String name) {
        this.researcherId = researcherId;
        this.name = name;
    }

    // --- Getters and Setters ---

    public String getResearcherId() {
        return researcherId;
    }

    public void setResearcherId(String researcherId) {
        this.researcherId = researcherId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}