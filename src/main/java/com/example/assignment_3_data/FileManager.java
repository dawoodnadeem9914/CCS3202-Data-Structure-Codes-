package com.example.assignment_3_data;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * FileManager handles all file I/O operations for the software store
 */
public class FileManager {
    private static final String FILENAME = "software.txt";

    /**
     * Loads all software from the file into the BST
     */
    public static SoftwareBST loadFromFile() {
        SoftwareBST bst = new SoftwareBST();
        File file = new File(FILENAME);

        if (!file.exists()) {
            createInitialFile();
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int position = 0;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\t+");
                    if (parts.length >= 4) {
                        String name = parts[0].trim();
                        String version = parts[1].trim();
                        int quantity = Integer.parseInt(parts[2].trim());
                        double price = Double.parseDouble(parts[3].trim());

                        // Only add to BST if quantity > 0
                        if (quantity > 0) {
                            Software software = new Software(name, version, quantity, price, position);
                            bst.insert(software);
                        }
                    }
                    position++;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

        return bst;
    }

    /**
     * Updates the quantity of a software in the file
     */
    public static void updateQuantityInFile(int filePosition, int newQuantity) {
        try {
            List<String> lines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(FILENAME));
            String line;
            int currentPos = 0;

            while ((line = br.readLine()) != null) {
                if (currentPos == filePosition) {
                    String[] parts = line.split("\t+");
                    if (parts.length >= 4) {
                        line = String.format("%s\t%s\t%d\t%s",
                                parts[0], parts[1], newQuantity, parts[3]);
                    }
                }
                lines.add(line);
                currentPos++;
            }
            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter(FILENAME));
            for (String l : lines) {
                bw.write(l);
                bw.newLine();
            }
            bw.close();

        } catch (IOException e) {
            System.err.println("Error updating file: " + e.getMessage());
        }
    }

    /**
     * Adds a new software to the end of the file
     */
    public static int addSoftwareToFile(Software software) {
        try {
            // Count current lines to get position
            int position = 0;
            BufferedReader br = new BufferedReader(new FileReader(FILENAME));
            while (br.readLine() != null) {
                position++;
            }
            br.close();

            // Append new software
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILENAME, true));
            bw.write(String.format("%s\t%s\t%d\t%.2f",
                    software.getName(),
                    software.getVersion(),
                    software.getQuantity(),
                    software.getPrice()));
            bw.newLine();
            bw.close();

            return position;

        } catch (IOException e) {
            System.err.println("Error adding to file: " + e.getMessage());
            return -1;
        }
    }

    /**
     * Cleans up the file by removing entries with 0 quantity
     */
    public static void cleanupFile() {
        try {
            List<String> validLines = new ArrayList<>();
            BufferedReader br = new BufferedReader(new FileReader(FILENAME));
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("\t+");
                    if (parts.length >= 4) {
                        int quantity = Integer.parseInt(parts[2].trim());
                        if (quantity > 0) {
                            validLines.add(line);
                        }
                    }
                }
            }
            br.close();

            // Write back only valid lines
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILENAME));
            for (String l : validLines) {
                bw.write(l);
                bw.newLine();
            }
            bw.close();

        } catch (IOException e) {
            System.err.println("Error cleaning up file: " + e.getMessage());
        }
    }

    /**
     * Creates initial file with sample data if it doesn't exist
     */
    private static void createInitialFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILENAME))) {
            bw.write("Adobe Photoshop\t7.0\t21\t580.00");
            bw.newLine();
            bw.write("Norton Utilities\t\t10\t30.00");
            bw.newLine();
            bw.write("Norton SystemWorks\t\t6\t50.00");
            bw.newLine();
            bw.write("Visual J++ Professional\t6.0\t19\t100.00");
            bw.newLine();
            bw.write("Visual J++ Standard\t6.0\t27\t40.00");
            bw.newLine();
        } catch (IOException e) {
            System.err.println("Error creating initial file: " + e.getMessage());
        }
    }
}