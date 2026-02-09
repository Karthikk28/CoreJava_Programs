package Encapsulation;

import java.util.*;

public class PseudoCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> pseudoCodeLines = new ArrayList<>();

        System.out.println("Enter pseudo-code lines (type 'END' to stop):");
        while (true) {
            String line = sc.nextLine();
            if (line.equalsIgnoreCase("END")) break;
            pseudoCodeLines.add(line);
            if (pseudoCodeLines.size() >= 1000) break;
        }
        int validCount = 0, errorCount = 0, skippedCount = 0;
        int loopCount = 0, conditionalCount = 0, functionCount = 0;

        for (String line : pseudoCodeLines) {
            boolean isSkipped = false, isValid = false, isError = false;
            if (line.startsWith("#")) {
                skippedCount++;
                isSkipped = true;
            } else {
                if (line.endsWith(";")) {
                    validCount++;
                    isValid = true;
                    if (line.contains("for") || line.contains("while")) {
                        loopCount++;
                    }
                    if (line.contains("if") || line.contains("else")) {
                        conditionalCount++;
                    }
                    if (line.contains("function") || line.contains("def")) {
                        functionCount++;
                    }
                } else {
                    errorCount++;
                    isError = true;
                }
            }
            if (isSkipped) {
                System.out.println("Skipped: " + line);
            } else if (isValid) {
                System.out.println("Valid: " + line);
            } else if (isError) {
                System.out.println("Syntax Error: " + line);
            }
        }
        System.out.println("\n--- Processing Summary ---");
        System.out.println("Total lines: " + pseudoCodeLines.size());
        System.out.println("Valid lines: " + validCount);
        System.out.println("Syntax errors: " + errorCount);
        System.out.println("Skipped lines: " + skippedCount);
        System.out.println("Loops found: " + loopCount);
        System.out.println("Conditionals found: " + conditionalCount);
        System.out.println("Function blocks found: " + functionCount);
        sc.close();
    }
   
}

