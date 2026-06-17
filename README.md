<div align="center">

# 🗃️ Data Structures in Java

### *Clean, well-commented implementations of fundamental data structures and algorithms*

[![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](#)
[![Data Structures](https://img.shields.io/badge/Data_Structures-0078D4?style=for-the-badge&logo=databricks&logoColor=white)](#)
[![Algorithms](https://img.shields.io/badge/Algorithms-00C853?style=for-the-badge&logo=codeforces&logoColor=white)](#)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow?style=for-the-badge)](LICENSE)

<br/>

> The building blocks of every efficient software system — implemented from scratch in Java.

</div>

---

## 📋 Overview

This repository contains clean Java implementations of the fundamental data structures and algorithms covered in **CCS3202 — Data Structures** at University Putra Malaysia (UPM).

Each implementation is written from first principles (no hidden library magic), with commented code to explain the logic behind each operation. Ideal as a study reference for CS students or anyone preparing for technical interviews.

---

## 📦 What's Included

### Linear Data Structures

| Structure | Operations Covered |
|---|---|
| **Arrays** | Insertion, deletion, searching, sorting |
| **Singly Linked List** | Insert (head/tail/middle), delete, traverse, search |
| **Doubly Linked List** | Bidirectional traversal, insert, delete |
| **Stack** | Push, pop, peek, isEmpty — array & linked list implementations |
| **Queue** | Enqueue, dequeue, front, rear — array & linked list implementations |
| **Circular Queue** | Wrap-around insertion, overflow detection |

### Non-Linear Data Structures

| Structure | Operations Covered |
|---|---|
| **Binary Tree** | Insert, inorder / preorder / postorder traversal |
| **Binary Search Tree (BST)** | Search, insert, delete, min/max |

### Sorting Algorithms

| Algorithm | Time Complexity | Space |
|---|---|---|
| Bubble Sort | O(n²) | O(1) |
| Selection Sort | O(n²) | O(1) |
| Insertion Sort | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n) |

### Searching Algorithms

| Algorithm | Time Complexity | Requirement |
|---|---|---|
| Linear Search | O(n) | Unsorted array |
| Binary Search | O(log n) | Sorted array |

---

## 🚀 Getting Started

```bash
# Clone the repository
git clone https://github.com/dawoodnadeem9914/CCS3202-Data-Structure-Codes-.git
cd CCS3202-Data-Structure-Codes-

# Compile a specific file (example)
javac LinkedList/SinglyLinkedList.java

# Run it
java LinkedList/SinglyLinkedList
```

Or open the project in **IntelliJ IDEA** or **Eclipse** and run any file directly.

---

## 💡 Example: Singly Linked List

```java
public class SinglyLinkedList {
    Node head;

    // Insert at the end of the list
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Print all elements
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
}
```

---

## 🔮 Future Improvements

- [ ] Add AVL Trees and Red-Black Trees
- [ ] Add Graph algorithms (BFS, DFS, Dijkstra's)
- [ ] Add Hash Table implementation
- [ ] Add complexity analysis comments to each method
- [ ] Add JUnit 5 test cases for every data structure

---

## 👨‍💻 Author

**Dawood Nadeem**  
BSc Computer Science @ University Putra Malaysia (UPM)  
📧 [Captaindawood12@gmail.com](mailto:Captaindawood12@gmail.com)  
🔗 [GitHub](https://github.com/dawoodnadeem9914)

---

<div align="center">

*CCS3202 — Data Structures @ UPM*  
*⭐ Star this repo if it helped you study!*

</div>
