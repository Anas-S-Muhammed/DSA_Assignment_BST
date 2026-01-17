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
            System.out.println("Insert: " + matric + " (" + name + ", CGPA " + cgpa + ")");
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

    // *** ADDED (Member 2): search demo with printed result ***
    public void searchAndPrint(String matric) {
        Node result = search(matric);
        if (result != null) {
            System.out.println("Search " + matric + " -> FOUND: "
                    + result.name + " (CGPA " + result.cgpa + ")");
        } else {
            System.out.println("Search " + matric + " -> NOT FOUND");
        }
    }

    /* ---------- DELETE ---------- */
    public void delete(String matric) {
        root = deleteRec(root, matric);
    }

    private Node deleteRec(Node current, String matric) {
        if (current == null) {
            System.out.println("Delete failed. Matric not found: " + matric);
            return null;
        }

        int cmp = matric.compareTo(current.matric);

        if (cmp < 0)
            current.left = deleteRec(current.left, matric);
        else if (cmp > 0)
            current.right = deleteRec(current.right, matric);
        else {
            // Case 1: Leaf
            if (current.left == null && current.right == null)
                return null;

            // Case 2: One child
            if (current.left == null) return current.right;
            if (current.right == null) return current.left;

            // Case 3: Two children
            Node successor = minNode(current.right);
            current.matric = successor.matric;
            current.name = successor.name;
            current.cgpa = successor.cgpa;
            current.right = deleteRec(current.right, successor.matric);
        }
        return current;
    }

    // *** ADDED (Member 2): wrapper that labels 0 / 1 / 2 children cases ***
    public void deleteWithCaseInfo(String matric) {
        Node target = search(matric);

        if (target == null) {
            System.out.println("Delete " + matric + " -> node not found (no case)");
            // call original delete for consistency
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

        // use original delete logic
        delete(matric);
    }

    /* =========================
       Traversals
       ========================= */
    public void inorder() {
        inorderRec(root);
    }

    private void inorderRec(Node current) {
        if (current != null) {
            inorderRec(current.left);
            System.out.println(current.matric + " (" + current.name + ", CGPA " + current.cgpa + ")");
            inorderRec(current.right);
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
    private Node minNode(Node node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    /* ---------- BST DIAGRAM ---------- */
    public void printTree() {
        printTreeRec(root, "", true);
    }

    private void printTreeRec(Node node, String prefix, boolean isTail) {
        if (node == null) return;

        System.out.println(prefix + (isTail ? "└── " : "├── ")
                + node.matric + " (" + node.name + ", " + node.cgpa + ")");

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
           TEST CASE 1: FUNCTIONAL
           ========================= */
        StudentBST bst = new StudentBST();

        System.out.println("\n=== Insert Students ===");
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

        System.out.println("\n=== BST Diagram ===");
        bst.printTree();

        System.out.println("\n=== Inorder Traversal ===");
        bst.inorder();

        System.out.println("\n=== Search Test ===");
        searchTest(bst, "AIU103");
        searchTest(bst, "AIU999");

        System.out.println("\n=== Delete Tests ===");
        bst.delete("AIU114"); // leaf
        bst.delete("AIU120"); // one child
        bst.delete("AIU105"); // two children
        bst.inorder();

        /* =========================
           SORTING & SEARCH
           ========================= */
        List<Node> list = bst.toList();

        System.out.println("\n=== Linear Search (CGPA >= 3.50) ===");
        for (Node n : list)
            if (n.cgpa >= 3.50)
                System.out.println(n.matric + " (" + n.name + ", " + n.cgpa + ")");

        System.out.println("\n=== Merge Sort (By Name) ===");
        Sorting.mergeSort(list);
        list.forEach(n -> System.out.println(n.name + " (" + n.matric + ")"));

        System.out.println("\n=== Quick Sort (By CGPA Desc) ===");
        Sorting.quickSort(list, 0, list.size() - 1);
        list.forEach(n -> System.out.println(n.name + " " + n.cgpa));

        /* =========================
           TEST CASE 2: EDGE CASES
           ========================= */
        System.out.println("\n=== TEST CASE 2: EDGE CASES ===");
        StudentBST edgeBST = new StudentBST();
        edgeBST.delete("AIU999");
        edgeBST.insert("Test", "AIU200", 3.0);
        edgeBST.insert("Test", "AIU200", 3.0);
        edgeBST.delete("AIU200");

        /* =========================
           TEST CASE 3: PERFORMANCE
           ========================= */
        performanceTest();

        /* =========================
           CSV GENERATION
           ========================= */
        generateCSV("students.csv", 20);

        /* ====================================================
           *** ADDED: CLEAR DEMO FOR MEMBER 1 & 2 RESPONSIBILITIES
           ==================================================== */

        System.out.println("\n=== MEMBER 1 DEMO: DUPLICATE HANDLING ===");
        bst.insert("Ali-duplicate", "AIU105", 4.00); // should be rejected

        System.out.println("\n=== MEMBER 2 DEMO: SEARCH OPERATION ===");
        bst.searchAndPrint("AIU103"); // existing matric
        bst.searchAndPrint("AIU999"); // non-existing

        System.out.println("\n=== MEMBER 2 DEMO: DELETE CASES (0, 1, 2 CHILDREN) ===");
        StudentBST demoBST = new StudentBST();
        // Build a small tree:
        //          M10
        //         /   \
        //      M05    M20
        //            /   \
        //          M15   M25
        demoBST.insert("Root", "M10", 3.00);
        demoBST.insert("LeftLeaf", "M05", 3.10);
        demoBST.insert("RightInternal", "M20", 3.20);
        demoBST.insert("RightLeftLeaf", "M15", 3.30);
        demoBST.insert("RightRightLeaf", "M25", 3.40);

        // Case 0: leaf
        demoBST.deleteWithCaseInfo("M15");
        // Case 1: node with one child
        demoBST.deleteWithCaseInfo("M20");
        // Case 2: node with two children (root still has left and right)
        demoBST.deleteWithCaseInfo("M10");
    }

    private static void searchTest(StudentBST bst, String id) {
        Node result = bst.search(id);
        if (result != null)
            System.out.println("FOUND: " + result.name + " " + result.cgpa);
        else
            System.out.println("NOT FOUND: " + id);
    }

    private static void performanceTest() {
        StudentBST bst = new StudentBST();
        Random r = new Random();
        int n = 1000;

        long start, end;

        start = System.nanoTime();
        for (int i = 0; i < n; i++)
            bst.insert("S" + i, "ID" + i, r.nextDouble() * 4);
        end = System.nanoTime();
        System.out.println("\nInsert time: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < 100; i++)
            bst.search("ID" + r.nextInt(n));
        end = System.nanoTime();
        System.out.println("Search time: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int i = 0; i < 100; i++)
            bst.delete("ID" + r.nextInt(n));
        end = System.nanoTime();
        System.out.println("Delete time: " + (end - start) + " ns");

        start = System.nanoTime();
        bst.inorder();
        end = System.nanoTime();
        System.out.println("Inorder time: " + (end - start) + " ns");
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
            System.out.println("\nCSV generated: " + filename);
        } catch (Exception e) {
            System.out.println("CSV error");
        }
    }
}
