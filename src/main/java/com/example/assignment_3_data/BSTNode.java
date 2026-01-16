package com.example.assignment_3_data;

/**
 * BSTNode represents a node in the Binary Search Tree
 */
public class BSTNode {
    private Software data;
    private BSTNode left;
    private BSTNode right;

    public BSTNode(Software data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }

    // Getters and Setters
    public Software getData() { return data; }
    public void setData(Software data) { this.data = data; }

    public BSTNode getLeft() { return left; }
    public void setLeft(BSTNode left) { this.left = left; }

    public BSTNode getRight() { return right; }
    public void setRight(BSTNode right) { this.right = right; }
}