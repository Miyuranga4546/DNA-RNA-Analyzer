package model;

import java.io.File;
import java.io.FileWriter;
import java.io.FileOutputStream;
import java.io.IOException;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;

public class AnalysisReport {
    
    private GenomicSample sample;
    private Researcher researcher;
    
    // Output fields for the final report
    private String sequenceType;
    private int sequenceLength; // NEW: Advanced metric
    private String baseFrequencies; // NEW: Advanced metric
    private String gcContentOutput;
    private String reverseComplementOutput;
    private String rnaOutput;
    private String proteinOutput;

    public AnalysisReport(GenomicSample sample, Researcher researcher) {
        this.sample = sample;
        this.researcher = researcher;
    }

    // NEW: Helper method to calculate nucleotide occurrences
    private String calculateFrequencies(String sequence, boolean isDNA) {
        int countA = 0, countC = 0, countG = 0, countT_U = 0;
        for (char c : sequence.toCharArray()) {
            if (c == 'A') countA++;
            else if (c == 'C') countC++;
            else if (c == 'G') countG++;
            else if (c == 'T' || c == 'U') countT_U++;
        }
        
        if (isDNA) {
            return String.format("A: %d | T: %d | C: %d | G: %d", countA, countT_U, countC, countG);
        } else {
            return String.format("A: %d | U: %d | C: %d | G: %d", countA, countT_U, countC, countG);
        }
    }

    // This method determines what kind of sequence we have and runs the right calculations
    public void generateReportData() {
        Sequence seq = sample.getSequenceData();
        sequenceLength = seq.getLength(); // Store length for the report
        
        // Use 'instanceof' to check if the sequence is DNA or RNA
        if (seq instanceof DNASequence) {
            DNASequence dna = (DNASequence) seq;
            sequenceType = "DNA";
            baseFrequencies = calculateFrequencies(dna.getRawData(), true); // Calculate DNA bases
            gcContentOutput = String.format("%.2f%%", dna.calculateGCContent());
            reverseComplementOutput = dna.getReverseComplement();
            rnaOutput = dna.transcribeToRNA();
            proteinOutput = "N/A (Requires RNA)";
            
        } else if (seq instanceof RNASequence) {
            RNASequence rna = (RNASequence) seq;
            sequenceType = "RNA";
            baseFrequencies = calculateFrequencies(rna.getRawData(), false); // Calculate RNA bases
            gcContentOutput = "N/A"; 
            reverseComplementOutput = "N/A";
            rnaOutput = rna.getRawData();
            proteinOutput = rna.translateToProtein(); // Now uses the advanced 64-codon map!
        }
    }

    // Feature: Export to .TXT File (Using Try-With-Resources for safety)
    public void exportToTextFile(File fileToSave) throws IOException {
        
        // This ensures the file is properly closed after writing, preventing memory leaks
        try (FileWriter writer = new FileWriter(fileToSave)) {
            writer.write("=== GENOMIC ANALYSIS REPORT ===\n");
            writer.write("Researcher ID: " + researcher.getResearcherId() + " (" + researcher.getName() + ")\n");
            writer.write("Sample ID: " + sample.getSampleId() + "\n");
            writer.write("Organism: " + sample.getOrganism() + "\n");
            writer.write("Sequence Type: " + sequenceType + "\n");
            writer.write("Sequence Length: " + sequenceLength + " base pairs\n");
            writer.write("Base Frequencies: " + baseFrequencies + "\n");
            writer.write("-----------------------------------\n");
            writer.write("Raw Sequence: " + sample.getSequenceData().getRawData() + "\n");
            writer.write("Reverse Complement: " + reverseComplementOutput + "\n");
            writer.write("RNA Sequence: " + rnaOutput + "\n");
            writer.write("Protein Chain: " + proteinOutput + "\n");
            writer.write("GC Content: " + gcContentOutput + "\n");
        }
    }

    // Feature: Export to .PDF File
    public void exportToPDF(File fileToSave) throws IOException {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(fileToSave));
            document.open();
            
            // Add a bold title
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            document.add(new Paragraph("=== GENOMIC ANALYSIS REPORT ===", titleFont));
            document.add(new Paragraph("\n")); // Empty line for spacing
            
            // Add the actual biological data
            document.add(new Paragraph("Researcher ID: " + researcher.getResearcherId() + " (" + researcher.getName() + ")"));
            document.add(new Paragraph("Sample ID: " + sample.getSampleId()));
            document.add(new Paragraph("Organism: " + sample.getOrganism()));
            document.add(new Paragraph("Sequence Type: " + sequenceType));
            document.add(new Paragraph("Sequence Length: " + sequenceLength + " base pairs"));
            document.add(new Paragraph("Base Frequencies: " + baseFrequencies));
            document.add(new Paragraph("-------------------------------------------------------------------"));
            document.add(new Paragraph("Raw Sequence: " + sample.getSequenceData().getRawData()));
            document.add(new Paragraph("Reverse Complement: " + reverseComplementOutput));
            document.add(new Paragraph("RNA Sequence: " + rnaOutput));
            document.add(new Paragraph("Protein Chain: " + proteinOutput));
            document.add(new Paragraph("GC Content: " + gcContentOutput));
            
        } catch (DocumentException e) {
            // Convert the iText exception into a standard Java IOException
            throw new IOException("Error generating PDF document: " + e.getMessage());
        } finally {
            if (document.isOpen()) {
                document.close();
            }
        }
    }
}