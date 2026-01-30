import java.util.*;
import java.io.*;

/* =========================
   Member 1: Node + BST Core
   ========================= */
class Node {
    String name;
    String matric;
    double cgpa;
    Node left, right;

    Node(String name, String matric, double cgpa) {
        this.name = name;
        this.matric = matric;
        this.cgpa = cgpa;
        left = right = null;
    }
}

/* =========================
   Member 2: Search & Delete
   ========================= */
class StudentBST {
    private Node root;

    /* ---------- INSERT ---------- */
    public void insert(String name, String matric, double cgpa) {
        root = insertRec(root, name, matric, cgpa);
    }

    private Node insertRec(Node current, String name, String matric, double cgpa) {
        if (current == null) {
            System.out.println("Insert: " + matric + " (" + name + ", CGPA " + String.format("%.2f", cgpa) + ")");
            return new Node(name, matric, cgpa);
        }

        int cmp = matric.compareTo(current.matric);

        if (cmp < 0)
            current.left = insertRec(current.left, name, matric, cgpa);
        else if (cmp > 0)
            current.right = insertRec(current.right, name, matric, cgpa);
        else
            System.out.println("Duplicate matric rejected: " + matric);

        return current;
    }

    /* ---------- SEARCH ---------- */
    public Node search(String matric) {
        return searchRec(root, matric);
    }

    private Node searchRec(Node current, String matric) {
        if (current == null) return null;
        int cmp = matric.compareTo(current.matric);
        if (cmp == 0) return current;
        if (cmp < 0) return searchRec(current.left, matric);
        return searchRec(current.right, matric);
    }

    // Search with formatted output (Item 11: Multi-line format)
    public void searchAndPrint(String matric) {
        Node result = search(matric);
        System.out.println("Search Matric Number: " + matric);
        if (result != null) {
            System.out.println("Result: FOUND");
            System.out.println("Name: " + result.name);
            System.out.println("CGPA: " + String.format("%.2f", result.cgpa));
        } else {
            System.out.println("Result: NOT FOUND");
        }
    }

    /* ---------- DELETE ---------- */
    public boolean delete(String matric) {  // Item 1: Return boolean
        int[] deleted = {0};
        root = deleteRec(root, matric, deleted);
        return deleted[0] == 1;
    }

    private Node deleteRec(Node current, String matric, int[] deleted) {
        if (current == null) {
            System.out.println("Delete failed. Matric not found: " + matric);
            return null;
        }

        int cmp = matric.compareTo(current.matric);

        if (cmp < 0)
            current.left = deleteRec(current.left, matric, deleted);
        else if (cmp > 0)
            current.right = deleteRec(current.right, matric, deleted);
        else {
            deleted[0] = 1;
            System.out.println("Delete: " + matric + " (" + current.name + ") SUCCESS");
            
            // Case 1: Leaf
            if (current.left == null && current.right == null)
                return null;

            // Case 2: One child
            if (current.left == null) return current.right;
            if (current.right == null) return current.left;

            // Case 3: Two children
            Node successor = getMinNodeHelper(current.right);
            current.matric = successor.matric;
            current.name = successor.name;
            current.cgpa = successor.cgpa;
            current.right = deleteRec(current.right, successor.matric, deleted);
        }
        return current;
    }

    // Delete with case info
    public void deleteWithCaseInfo(String matric) {
        Node target = search(matric);

        if (target == null) {
            System.out.println("Delete " + matric + " -> node not found (no case)");
            delete(matric);
            return;
        }

        int children = 0;
        if (target.left != null) children++;
        if (target.right != null) children++;

        if (children == 0) {
            System.out.println("Delete " + matric + " -> CASE 0 (leaf node, 0 children)");
        } else if (children == 1) {
            System.out.println("Delete " + matric + " -> CASE 1 (node with 1 child)");
        } else {
            System.out.println("Delete " + matric + " -> CASE 2 (node with 2 children)");
        }

        delete(matric);
    }

    /* =========================
       Traversals
       ========================= */
    public void inorder() {
        System.out.println("--- In-order Traversal ---");
        if (root == null) {
            System.out.println("(Tree is empty)");
            return;
        }
        inorderRec(root);
    }

    private void inorderRec(Node current) {
        if (current != null) {
            inorderRec(current.left);
            System.out.println(current.matric + " (" + current.name + ", CGPA " + String.format("%.2f", current.cgpa) + ")");
            inorderRec(current.right);
        }
    }

    // Item 2: Preorder Traversal
    public void preorder() {
        System.out.println("--- Pre-order Traversal ---");
        if (root == null) {
            System.out.println("(Tree is empty)");
            return;
        }
        preorderRec(root);
    }

    private void preorderRec(Node current) {
        if (current != null) {
            System.out.println(current.matric + " (" + current.name + ", CGPA " + String.format("%.2f", current.cgpa) + ")");
            preorderRec(current.left);
            preorderRec(current.right);
        }
    }

    // Item 3: Postorder Traversal
    public void postorder() {
        System.out.println("--- Post-order Traversal ---");
        if (root == null) {
            System.out.println("(Tree is empty)");
            return;
        }
        postorderRec(root);
    }

    private void postorderRec(Node current) {
        if (current != null) {
            postorderRec(current.left);
            postorderRec(current.right);
            System.out.println(current.matric + " (" + current.name + ", CGPA " + String.format("%.2f", current.cgpa) + ")");
        }
    }

    // Item 4: Levelorder Traversal
    public void levelorder() {
        System.out.println("--- Level-order Traversal ---");
        if (root == null) {
            System.out.println("(Tree is empty)");
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while (!q.isEmpty()) {
            Node curr = q.poll();
            System.out.println(curr.matric + " (" + curr.name + ", CGPA " + String.format("%.2f", curr.cgpa) + ")");
            if (curr.left != null) q.add(curr.left);
            if (curr.right != null) q.add(curr.right);
        }
    }

    public List<Node> toList() {
        List<Node> list = new ArrayList<>();
        toListRec(root, list);
        return list;
    }

    private void toListRec(Node current, List<Node> list) {
        if (current != null) {
            toListRec(current.left, list);
            list.add(current);
            toListRec(current.right, list);
        }
    }

    /* ---------- Utilities ---------- */
    private Node getMinNodeHelper(Node node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    // Item 5: height() public method
    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node current) {
        if (current == null) return -1;
        return 1 + Math.max(heightRec(current.left), heightRec(current.right));
    }

    // Item 6: countNodes() public method
    public int countNodes() {
        return countRec(root);
    }

    private int countRec(Node current) {
        if (current == null) return 0;
        return 1 + countRec(current.left) + countRec(current.right);
    }

    // Item 7: getMinNode() public method
    public Node getMinNode() {
        if (root == null) return null;
        return getMinNodeHelper(root);
    }

    // Item 8: getMaxNode() public method
    public Node getMaxNode() {
        if (root == null) return null;
        Node current = root;
        while (current.right != null)
            current = current.right;
        return current;
    }

    public boolean isEmpty() {
        return root == null;
    }

    /* ---------- BST DIAGRAM ---------- */
    public void printTree() {
        System.out.println("=== BST Diagram ===");
        if (root == null) {
            System.out.println("(Tree is empty)");
            return;
        }
        printTreeRec(root, "", true);
    }

    private void printTreeRec(Node node, String prefix, boolean isTail) {
        if (node == null) return;

        System.out.println(prefix + (isTail ? "└── " : "├── ")
                + node.matric + " (" + node.name + ", " + String.format("%.2f", node.cgpa) + ")");

        if (node.left != null || node.right != null) {
            if (node.right != null)
                printTreeRec(node.right, prefix + (isTail ? "    " : "│   "), false);
            if (node.left != null)
                printTreeRec(node.left, prefix + (isTail ? "    " : "│   "), true);
        }
    }
}

/* =========================
   Member 3: Sorting
   ========================= */
class Sorting {

    /* ---------- MERGE SORT (Name) ---------- */
    public static void mergeSort(List<Node> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        List<Node> left = new ArrayList<>(list.subList(0, mid));
        List<Node> right = new ArrayList<>(list.subList(mid, list.size()));

        mergeSort(left);
        mergeSort(right);
        merge(list, left, right);
    }

    private static void merge(List<Node> list, List<Node> left, List<Node> right) {
        int i = 0, j = 0, k = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).name.compareTo(right.get(j).name) <= 0)
                list.set(k++, left.get(i++));
            else
                list.set(k++, right.get(j++));
        }

        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }

    /* ---------- QUICK SORT (CGPA DESC) ---------- */
    public static void quickSort(List<Node> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1);
            quickSort(list, pi + 1, high);
        }
    }

    private static int partition(List<Node> list, int low, int high) {
        double pivot = list.get(high).cgpa;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (list.get(j).cgpa >= pivot) {
                i++;
                Collections.swap(list, i, j);
            }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }
}

/* =========================
   Member 5: Main & Testing
   ========================= */
public class StudentBSTSystem {

    public static void main(String[] args) {

        /* =========================
           TEST CASE 1: FUNCTIONAL TESTING (Item 9)
           ========================= */
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST CASE 1: FUNCTIONAL TESTING");
        System.out.println("=".repeat(70) + "\n");

        StudentBST bst = new StudentBST();

        System.out.println("=== Insert Students ===");
        bst.insert("Ali", "AIU105", 3.45);
        bst.insert("Aisyah", "AIU101", 3.20);
        bst.insert("Daniel", "AIU110", 3.80);
        bst.insert("Farah", "AIU103", 3.65);
        bst.insert("Hafiz", "AIU108", 3.50);
        bst.insert("Aina", "AIU102", 3.10);
        bst.insert("Zack", "AIU120", 2.90);
        bst.insert("Bella", "AIU115", 3.00);
        bst.insert("Chris", "AIU111", 3.60);
        bst.insert("Ema", "AIU109", 3.30);
        bst.insert("Ivan", "AIU104", 3.55);
        bst.insert("Nora", "AIU107", 3.40);
        bst.insert("Kamal", "AIU106", 3.25);
        bst.insert("Lina", "AIU113", 3.70);
        bst.insert("Mira", "AIU114", 3.15);
        bst.insert("Zuri", "AIU114", 3.15);

        System.out.println("\n15 students inserted successfully.\n");

        bst.printTree();

        System.out.println("\n=== In-order Traversal (Sorted by ID_Number) ===");
        bst.inorder();

        System.out.println("\n=== BST Search (by Matric Number) ===");
        bst.searchAndPrint("AIU103");
        System.out.println();
        bst.searchAndPrint("AIU999");

        System.out.println("\n=== Delete Test Cases ===");
        System.out.println("--- Deleting leaf (AIU114) ---");
        bst.delete("AIU114");
        
        System.out.println("\n--- Deleting node with one child (AIU120) ---");
        bst.delete("AIU120");
        
        System.out.println("\n--- Deleting node with two children (AIU105) ---");
        bst.delete("AIU105");

        System.out.println("\n=== In-order Traversal After Deletions ===");
        bst.inorder();

        /* =========================
           SORTING & SEARCH
           ========================= */
        List<Node> list = bst.toList();

        System.out.println("\n=== Linear Search (CGPA >= 3.50) ===");
        for (Node n : list)
            if (n.cgpa >= 3.50)
                System.out.println(n.matric + " (" + n.name + ", " + String.format("%.2f", n.cgpa) + ")");

        // Item 12: Sorting output with complete info
        System.out.println("\n=== Merge Sort (by Name A-Z) ===");
        Sorting.mergeSort(list);
        for (Node n : list)
            System.out.println(n.name + " (" + n.matric + ", " + String.format("%.2f", n.cgpa) + ")");

        System.out.println("\n=== Quick Sort (by CGPA, Descending) ===");
        Sorting.quickSort(list, 0, list.size() - 1);
        for (Node n : list)
            System.out.println(n.name + " (" + n.matric + ", " + String.format("%.2f", n.cgpa) + ")");

        /* =========================
           TEST CASE 2: EDGE CASES (Item 9)
           ========================= */
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST CASE 2: EDGE CASES");
        System.out.println("=".repeat(70) + "\n");

        StudentBST edgeBST = new StudentBST();

        System.out.println("--- Edge Case 1: Delete on empty tree ---");
        edgeBST.delete("AIU999");

        // Item 14: Edge case statistics
        System.out.println("\n--- Edge Case 2: Operations on empty tree ---");
        System.out.println("Is tree empty? " + edgeBST.isEmpty());
        System.out.println("Count nodes: " + edgeBST.countNodes());
        System.out.println("Height: " + edgeBST.height());
        edgeBST.inorder();

        System.out.println("\n--- Edge Case 3: Single node tree ---");
        edgeBST.insert("Test", "AIU200", 3.0);
        edgeBST.printTree();
        edgeBST.delete("AIU200");
        System.out.println("After deletion, is empty? " + edgeBST.isEmpty());

        System.out.println("\n--- Edge Case 4: Duplicate matric insertion ---");
        edgeBST.insert("Test", "AIU200", 3.0);
        edgeBST.insert("Test", "AIU200", 3.0);

        System.out.println("\n--- Edge Case 5: Delete non-existing matric ---");
        edgeBST.delete("AIU999");

        /* =========================
           ALL TRAVERSAL TYPES
           ========================= */
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ALL TRAVERSAL TYPES");
        System.out.println("=".repeat(70) + "\n");

        bst.inorder();
        System.out.println();
        bst.preorder();
        System.out.println();
        bst.postorder();
        System.out.println();
        bst.levelorder();

        /* =========================
           UTILITY METHODS & STATISTICS (Item 13)
           ========================= */
        System.out.println("\n" + "=".repeat(70));
        System.out.println("UTILITY METHODS & STATISTICS");
        System.out.println("=".repeat(70) + "\n");

        System.out.println("Tree Statistics:");
        System.out.println("  Height: " + bst.height());
        System.out.println("  Total Nodes: " + bst.countNodes());
        System.out.println("  Is Empty: " + bst.isEmpty());

        Node minNode = bst.getMinNode();
        Node maxNode = bst.getMaxNode();
        
        if (minNode != null) {
            System.out.println("  Min Node (smallest matric): " + minNode.matric + " (" + minNode.name + ")");
        }
        if (maxNode != null) {
            System.out.println("  Max Node (largest matric): " + maxNode.matric + " (" + maxNode.name + ")");
        }

        /* =========================
           TEST CASE 3: PERFORMANCE EVALUATION (Item 9 & 10)
           ========================= */
        System.out.println("\n" + "=".repeat(70));
        System.out.println("TEST CASE 3: PERFORMANCE EVALUATION (n=1000)");
        System.out.println("=".repeat(70) + "\n");

        performanceTest();

        /* =========================
           CSV GENERATION
           ========================= */
        System.out.println("\n" + "=".repeat(70));
        generateCSV("students.csv", 20);
        System.out.println("=".repeat(70) + "\n");

        /* ====================================================
           DEMO FOR MEMBER 1 & 2 RESPONSIBILITIES
           ==================================================== */

        System.out.println("\n=== MEMBER 1 DEMO: DUPLICATE HANDLING ===");
        bst.insert("Ali-duplicate", "AIU105", 4.00);

        System.out.println("\n=== MEMBER 2 DEMO: SEARCH OPERATION ===");
        bst.searchAndPrint("AIU103");
        System.out.println();
        bst.searchAndPrint("AIU999");

        System.out.println("\n=== MEMBER 2 DEMO: DELETE CASES (0, 1, 2 CHILDREN) ===");
        StudentBST demoBST = new StudentBST();
        demoBST.insert("Root", "M10", 3.00);
        demoBST.insert("LeftLeaf", "M05", 3.10);
        demoBST.insert("RightInternal", "M20", 3.20);
        demoBST.insert("RightLeftLeaf", "M15", 3.30);
        demoBST.insert("RightRightLeaf", "M25", 3.40);

        demoBST.deleteWithCaseInfo("M15");
        demoBST.deleteWithCaseInfo("M20");
        demoBST.deleteWithCaseInfo("M10");
    }

    private static void searchTest(StudentBST bst, String id) {
        Node result = bst.search(id);
        if (result != null)
            System.out.println("FOUND: " + result.name + " " + String.format("%.2f", result.cgpa));
        else
            System.out.println("NOT FOUND: " + id);
    }

    // Item 10: Performance test with proper formatting and Item 15: Randomized insertion
    private static void performanceTest() {
        StudentBST bst = new StudentBST();
        Random r = new Random();
        int n = 1000;

        System.out.println("Performing operations with n = " + n + " nodes...\n");

        // Item 15: Randomize insertion order
        List<Integer> ids = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            ids.add(i);
        }
        Collections.shuffle(ids);

        // INSERT TEST
        long start = System.nanoTime();
        for (int i : ids)
            bst.insert("S" + i, "ID" + String.format("%04d", i), 2.0 + r.nextDouble() * 2.0);
        long end = System.nanoTime();
        double insertTime = (end - start) / 1_000_000.0;
        System.out.printf("1. Insert %d nodes: %.2f ms (avg per node: %.4f ms)\n", n, insertTime, insertTime/n);

        // SEARCH TEST
        start = System.nanoTime();
        int foundCount = 0;
        for (int i = 0; i < 100; i++) {
            if (bst.search("ID" + String.format("%04d", r.nextInt(n))) != null)
                foundCount++;
        }
        end = System.nanoTime();
        double searchTime = (end - start) / 1_000_000.0;
        System.out.printf("2. Search 100 random keys: %.2f ms (found: %d, avg per search: %.4f ms)\n", 
            searchTime, foundCount, searchTime/100);

        // DELETE TEST
        start = System.nanoTime();
        int deletedCount = 0;
        for (int i = 0; i < 100; i++) {
            if (bst.delete("ID" + String.format("%04d", i)))
                deletedCount++;
        }
        end = System.nanoTime();
        double deleteTime = (end - start) / 1_000_000.0;
        System.out.printf("3. Delete 100 sequential keys: %.2f ms (deleted: %d)\n", deleteTime, deletedCount);

        // TRAVERSAL TEST
        start = System.nanoTime();
        bst.inorder();
        end = System.nanoTime();
        double traversalTime = (end - start) / 1_000_000.0;
        System.out.printf("4. Inorder traversal: %.2f ms\n", traversalTime);

        System.out.println("\nFinal Tree State:");
        System.out.println("  Remaining nodes: " + bst.countNodes());
        System.out.println("  Tree height: " + bst.height());
    }

    private static void generateCSV(String filename, int n) {
        try {
            PrintWriter pw = new PrintWriter(filename);
            Random r = new Random();
            pw.println("ID_Number,Name,CGPA");

            for (int i = 1; i <= n; i++) {
                pw.println("AIU" + (100 + i) + ",Student" + i + ","
                        + String.format("%.2f", 2.5 + r.nextDouble() * 1.5));
            }
            pw.close();
            System.out.println("CSV file generated: " + filename + " (" + n + " records)");
        } catch (Exception e) {
            System.out.println("CSV errorr");
        }
    }
}