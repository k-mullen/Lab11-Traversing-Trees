import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class BSTTest {

    private Node<Integer> deepCopyNode(Node<Integer> curr) {
        if (curr == null) {
            return null;
        }
        Node<Integer> copyCurr = new Node<Integer>(curr.getData());
        copyCurr.setLeft(curr.getLeft());
        copyCurr.setRight(curr.getRight());
        return copyCurr;
    }

    private BST<Integer> deepCopyTree(BST<Integer> curr) {
        BST<Integer> copyTree = new BST<Integer>();
        copyTree.setRoot(deepCopyNode(curr.getRoot()));
        return copyTree;
    }

    private Boolean deepCompareNodes(Node<Integer> n1, Node<Integer> n2) {
        if (n1 == null) { return (n2 == null); }
        if (n2 == null) { return false; }
        if (n1.getData().compareTo(n2.getData()) != 0) { return false; }
        if (!deepCompareNodes(n1.getLeft(),n2.getLeft())) { return false; }
        return deepCompareNodes(n1.getRight(),n2.getRight());
    }

    private Boolean compareTreesEqual(Node<Integer> t1, Node<Integer> t2) {
        if (t1 == null) {
            if (t2 == null) return true;
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t2 == null) {
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t1.getData().compareTo(t2.getData()) != 0) {
            System.out.println("T1 has " + t1.getData() + " and T2 has " + t2.getData());
        }
        return ((t1.getData().compareTo(t2.getData()) == 0) &&
                compareTreesEqual(t1.getLeft(),t2.getLeft()) &&
                compareTreesEqual(t1.getRight(),t2.getRight()));
    }

    private static Boolean arraysEqual(ArrayList<Integer> a1, ArrayList<Integer> a2) {
        if (a1.size() != a2.size()) return false;
        for (int i = 0; i < a1.size(); i++) {
            if (a1.get(i).compareTo(a2.get(i)) != 0) return false;
        }
        return true;
    }

    @Test
    void testNonRecur() {
        BST<Integer> baseTree = new BST<Integer>();
        baseTree.insert(100);
        baseTree.insert(150);
        baseTree.insert(125);
        baseTree.insert(175);
        baseTree.insert(50);
        baseTree.insert(25);
        baseTree.insert(75);
        assertEquals(baseTree.getRoot().getData(),100);
        assertEquals(baseTree.getRoot().getLeft().getData(),50);
        assertEquals(baseTree.getRoot().getLeft().getLeft().getData(),25);
        assertEquals(baseTree.getRoot().getLeft().getRight().getData(),75);
        assertEquals(baseTree.getRoot().getRight().getData(),150);
        assertEquals(baseTree.getRoot().getRight().getLeft().getData(),125);
        assertEquals(baseTree.getRoot().getRight().getRight().getData(),175);
        assertNull(baseTree.getRoot().getLeft().getLeft().getLeft());
        assertNull(baseTree.getRoot().getLeft().getLeft().getRight());
        assertNull(baseTree.getRoot().getLeft().getRight().getLeft());
        assertNull(baseTree.getRoot().getLeft().getRight().getRight());
        assertNull(baseTree.getRoot().getRight().getLeft().getLeft());
        assertNull(baseTree.getRoot().getRight().getLeft().getRight());
        assertNull(baseTree.getRoot().getRight().getRight().getLeft());
        assertNull(baseTree.getRoot().getRight().getRight().getRight());

        Node<Integer> curr = baseTree.getRoot();
        Node<Integer> findR = baseTree.find(100);
        assertEquals(curr,findR);
        findR = baseTree.find(50);
        assertEquals(curr.getLeft(),findR);
        findR = baseTree.find(150);
        assertEquals(curr.getRight(),findR);
        findR = baseTree.find(25);
        assertEquals(curr.getLeft().getLeft(),findR);
        findR = baseTree.find(75);
        assertEquals(curr.getLeft().getRight(),findR);
        findR = baseTree.find(125);
        assertEquals(curr.getRight().getLeft(),findR);
        findR = baseTree.find(175);
        assertEquals(curr.getRight().getRight(),findR);
        findR = baseTree.find(30);
        assertNull(findR);
        findR = baseTree.find(200);
        assertNull(findR);

        curr = baseTree.getRoot();

        baseTree.recurRemove(75);
        assertNull(baseTree.recurFind(75));
        assertNull(curr.getLeft().getRight());
        baseTree.recurRemove(100);
        assertNull(baseTree.recurFind(100));
        assertEquals(curr.getData(),125);
        baseTree.recurRemove(125);
        assertNull(baseTree.recurFind(125));
        assertEquals(curr.getData(),150);
        assertEquals(curr.getRight().getData(),175);
        baseTree.recurRemove(25);
        assertNull(baseTree.recurFind(25));
        assertNull(curr.getLeft().getLeft());
        baseTree.recurRemove(150);
        assertNull(baseTree.recurFind(150));
        assertEquals(curr.getData(),175);
        baseTree.recurRemove(50);
        assertNull(baseTree.recurFind(50));
        assertNull(curr.getLeft());
        baseTree.recurRemove(175);
        assertNull(baseTree.recurFind(175));
        assertNull(baseTree.getRoot());
    }

    @Test
    void testRecur() {
        BST<Integer> baseTree = new BST<Integer>();
        baseTree.recurInsert(100);
        baseTree.recurInsert(150);
        baseTree.recurInsert(125);
        baseTree.recurInsert(175);
        baseTree.recurInsert(50);
        baseTree.recurInsert(25);
        baseTree.recurInsert(75);
        assertEquals(baseTree.getRoot().getData(),100);
        assertEquals(baseTree.getRoot().getLeft().getData(),50);
        assertEquals(baseTree.getRoot().getLeft().getLeft().getData(),25);
        assertEquals(baseTree.getRoot().getLeft().getRight().getData(),75);
        assertEquals(baseTree.getRoot().getRight().getData(),150);
        assertEquals(baseTree.getRoot().getRight().getLeft().getData(),125);
        assertEquals(baseTree.getRoot().getRight().getRight().getData(),175);
        assertNull(baseTree.getRoot().getLeft().getLeft().getLeft());
        assertNull(baseTree.getRoot().getLeft().getLeft().getRight());
        assertNull(baseTree.getRoot().getLeft().getRight().getLeft());
        assertNull(baseTree.getRoot().getLeft().getRight().getRight());
        assertNull(baseTree.getRoot().getRight().getLeft().getLeft());
        assertNull(baseTree.getRoot().getRight().getLeft().getRight());
        assertNull(baseTree.getRoot().getRight().getRight().getLeft());
        assertNull(baseTree.getRoot().getRight().getRight().getRight());

        Node<Integer> curr = baseTree.getRoot();
        Node<Integer> findR = baseTree.recurFind(100);
        assertEquals(curr,findR);
        findR = baseTree.recurFind(50);
        assertEquals(curr.getLeft(),findR);
        findR = baseTree.recurFind(150);
        assertEquals(curr.getRight(),findR);
        findR = baseTree.recurFind(25);
        assertEquals(curr.getLeft().getLeft(),findR);
        findR = baseTree.recurFind(75);
        assertEquals(curr.getLeft().getRight(),findR);
        findR = baseTree.recurFind(125);
        assertEquals(curr.getRight().getLeft(),findR);
        findR = baseTree.recurFind(175);
        assertEquals(curr.getRight().getRight(),findR);
        findR = baseTree.recurFind(30);
        assertNull(findR);
        findR = baseTree.recurFind(200);
        assertNull(findR);

        curr = baseTree.getRoot();
        assertFalse(baseTree.remove(60));
        assertTrue(baseTree.remove(75));
        assertNull(curr.getLeft().getRight());
        assertTrue(baseTree.remove(100));
        assertEquals(curr.getData(),125);
        assertTrue(baseTree.remove(125));
        assertEquals(curr.getData(),150);
        assertEquals(curr.getRight().getData(),175);
        assertTrue(baseTree.remove(25));
        assertNull(curr.getLeft().getLeft());
        assertTrue(baseTree.remove(150));
        assertEquals(curr.getData(),175);
        assertTrue(baseTree.remove(50));
        assertNull(curr.getLeft());
        assertTrue(baseTree.remove(175));
        assertNull(baseTree.getRoot());
        assertFalse(baseTree.remove(50));
    }

    @Test
    void compareTest() {
        int N = 1000;
        Random random = new Random();
        BST<Integer> myTree = new BST<>();
        BST<Integer> myRTree = new BST<>();
        ArrayList<Integer> currValues = new ArrayList<Integer>();
        for (int i = 1; i <= N; i++) {
            Integer x = random.nextInt(100000);
            myTree.insert(x);
            myRTree.recurInsert(x);
            assertTrue(compareTreesEqual(myTree.getRoot(),myRTree.getRoot()));
            currValues.add(x);
        }
        Collections.sort(currValues);
        ArrayList<Integer> vInTree = myTree.getValuesInOrder();
        assertTrue(arraysEqual(currValues,vInTree));
        for (int i = N; i > 0; i--) {
            int indx = random.nextInt(i);
            myTree.remove(currValues.get(indx));
            myRTree.recurRemove(currValues.get(indx));
            assertTrue(compareTreesEqual(myTree.getRoot(),myRTree.getRoot()));
            currValues.remove(currValues.get(indx));
            vInTree = myTree.getValuesInOrder();
            assertTrue(arraysEqual(currValues,vInTree));
        }
    }

    @Test
    void testValuesInRange() {

        BST<Integer> tree = new BST<Integer>();

        tree.insert(50);
        tree.insert(25);
        tree.insert(10);
        tree.insert(15);
        tree.insert(30);
        tree.insert(80);
        tree.insert(60);
        tree.insert(70);
        tree.insert(90);
        tree.insert(95);

        assertEquals(
                new ArrayList<Integer>(
                        java.util.Arrays.asList(50, 60, 70)),
                tree.getValuesInRange(35, 75));

        assertEquals(
                new ArrayList<Integer>(
                        java.util.Arrays.asList(60, 70)),
                tree.getValuesInRange(50, 80));

        assertEquals(
                tree.getValuesInOrder(),
                tree.getValuesInRange(0, 100));

        assertEquals(
                new ArrayList<Integer>(
                        java.util.Arrays.asList(50)),
                tree.getValuesInRange(49, 51));

        assertTrue(tree.getValuesInRange(100, 200).isEmpty());

        assertTrue(tree.getValuesInRange(75, 35).isEmpty());

        assertTrue(tree.getValuesInRange(50, 50).isEmpty());
    }

    @Test
    void testValuesInRangeEmptyTree() {

        BST<Integer> tree = new BST<Integer>();

        assertTrue(tree.getValuesInRange(10, 50).isEmpty());
    }

    @Test
    void testPruningBelowRange() {

        BST<Integer> tree = new BST<Integer>();

        tree.insert(50);
        tree.insert(25);
        tree.insert(10);
        tree.insert(30);
        tree.insert(80);
        tree.insert(60);
        tree.insert(90);

        assertEquals(
                new ArrayList<Integer>(
                        java.util.Arrays.asList(60, 80, 90)),
                tree.getValuesInRange(55, 100));
    }
}