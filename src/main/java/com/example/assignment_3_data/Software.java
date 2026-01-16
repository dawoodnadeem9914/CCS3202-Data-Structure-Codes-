package com.example.assignment_3_data;


/**
 * Software class represents a software package in the store
 */
public class Software implements Comparable<Software> {
    private String name;
    private String version;
    private int quantity;
    private double price;
    private int filePosition;
    public Software(String name, String version, int quantity, double price, int filePosition) {
        this.name = name;
        this.version = version;
        this.quantity = quantity;
        this.price = price;
        this.filePosition = filePosition;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getFilePosition() { return filePosition; }
    public void setFilePosition(int filePosition) { this.filePosition = filePosition; }

    /**
     * Gets the key for BST comparison (name + version)
     */
    public String getKey() {
        return name + " " + version;
    }

    @Override
    public int compareTo(Software other) {
        return this.getKey().compareToIgnoreCase(other.getKey());
    }

    @Override
    public String toString() {
        return String.format("%-30s %-10s %8d %10.2f",
                name, version, quantity, price);
    }
}