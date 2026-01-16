package com.example.assignment_3_data;


import java.util.ArrayList;
import java.util.List;

/**
 * SoftwareBST manages the Binary Search Tree for software packages
 */
public class SoftwareBST {
    private BSTNode root;

    public SoftwareBST() {
        this.root = null;
    }

    /**
     * Inserts a new software into the BST
     */
    public void insert(Software software) {
        root = insertRec(root, software);
    }

    private BSTNode insertRec(BSTNode node, Software software) {
        if (node == null) {
            return new BSTNode(software);
        }

        int cmp = software.compareTo(node.getData());
        if (cmp < 0) {
            node.setLeft(insertRec(node.getLeft(), software));
        } else if (cmp > 0) {
            node.setRight(insertRec(node.getRight(), software));
        }
        // If equal, don't insert duplicate

        return node;
    }

    /**
     * Searches for a software by name and version
     */
    public Software search(String name, String version) {
        Software temp = new Software(name, version, 0, 0, 0);
        return searchRec(root, temp);
    }

    private Software searchRec(BSTNode node, Software software) {
        if (node == null) {
            return null;
        }

        int cmp = software.compareTo(node.getData());
        if (cmp < 0) {
            return searchRec(node.getLeft(), software);
        } else if (cmp > 0) {
            return searchRec(node.getRight(), software);
        } else {
            return node.getData();
        }
    }

    /**
     * Deletes a software from the BST
     */
    public void delete(String name, String version) {
        Software temp = new Software(name, version, 0, 0, 0);
        root = deleteRec(root, temp);
    }

    private BSTNode deleteRec(BSTNode node, Software software) {
        if (node == null) {
            return null;
        }

        int cmp = software.compareTo(node.getData());
        if (cmp < 0) {
            node.setLeft(deleteRec(node.getLeft(), software));
        } else if (cmp > 0) {
            node.setRight(deleteRec(node.getRight(), software));
        } else {
            // Node to be deleted found

            // Case 1: No child
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }
            // Case 2: One child
            else if (node.getLeft() == null) {
                return node.getRight();
            } else if (node.getRight() == null) {
                return node.getLeft();
            }
            // Case 3: Two children
            else {
                BSTNode successor = findMin(node.getRight());
                node.setData(successor.getData());
                node.setRight(deleteRec(node.getRight(), successor.getData()));
            }
        }

        return node;
    }

    private BSTNode findMin(BSTNode node) {
        while (node.getLeft() != null) {
            node = node.getLeft();
        }
        return node;
    }

    /**
     * Returns all software in the BST in sorted order (in-order traversal)
     */
    public List<Software> getAllSoftware() {
        List<Software> list = new ArrayList<>();
        inOrderTraversal(root, list);
        return list;
    }

    private void inOrderTraversal(BSTNode node, List<Software> list) {
        if (node != null) {
            inOrderTraversal(node.getLeft(), list);
            list.add(node.getData());
            inOrderTraversal(node.getRight(), list);
        }
    }

    /**
     * Checks if the tree is empty
     */
    public boolean isEmpty() {
        return root == null;
    }
}