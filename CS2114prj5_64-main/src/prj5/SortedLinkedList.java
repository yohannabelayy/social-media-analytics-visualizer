

package prj5;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

// -------------------------------------------------------------------------
/**
 * A linked list implementation that maintains its elements in sorted order upon
 * insertion.
 * 
 * @param <T>
 * @author anoshpithawalla
 * @version May 2, 2025
 */
public class SortedLinkedList<T> implements Iterable<T> {

    private static class Node<T> {
        private T value;
        private Node<T> next;

        Node(T value) {
            this.value = value;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;

    // ----------------------------------------------------------
    /**
     * Creates an empty SortedLinkedList..
     */
    public SortedLinkedList() {
        this.head = null;
        this.tail = null;
    }


    // ----------------------------------------------------------
    /**
     * Appends the specified element to the end of this list.
     * 
     * @param element
     *            this is the elemtn
     */
    public void add(T element) {
        Node<T> newNode = new Node<>(element);
        if (isEmpty()) {
            head = newNode;
        }
        else {
            tail.next = newNode;
        }
        tail = newNode;
    }


    // ----------------------------------------------------------
    /**
     * Returns a List containing all elements of this sorted linked list in
     * sequence.
     * 
     * @return a List of the list's elements in the order
     */
    public List<T> toList() {
        List<T> result = new LinkedList<>();
        for (Node<T> curr = head; curr != null; curr = curr.next) {
            result.add(curr.value);
        }
        return result;
    }


    private boolean isEmpty() {
        return head == null;
    }


    // ----------------------------------------------------------
    /**
     * Sorts this list in-place according to the order defined by the given
     * comparator
     * 
     * @param comparator
     *            this is the comparator
     */
    public void sort(Comparator<T> comparator) {
        if (head == null || head.next == null) {
            return;
        }

        Node<T> sorted = null;
        Node<T> current = head;

        while (current != null) {
            Node<T> next = current.next;
            sorted = insertInOrder(sorted, current, comparator);
            current = next;
        }

        head = sorted;
        tail = updateTail();
    }


    /**
     * This class inserts a node into the correct place in a singly linked list
     * by the comparator
     * 
     * @param sortedHead
     *            head of sorted list
     * @param nodeToInsert
     *            node to insert into the list
     * @param comp
     *            the compartor used to put the list in order
     * @return the head of the updated sorted list
     */
    private Node<T> insertInOrder(
        Node<T> sortedHead,
        Node<T> nodeToInsert,
        Comparator<T> comp) {
        if (sortedHead == null) {
            nodeToInsert.next = null;
            return nodeToInsert;
        }

        if (comp.compare(nodeToInsert.value, sortedHead.value) <= 0) {
            nodeToInsert.next = sortedHead;
            return nodeToInsert;
        }

        Node<T> current = sortedHead;
        while (current.next != null && comp.compare(nodeToInsert.value,
            current.next.value) > 0) {
            current = current.next;
        }

        nodeToInsert.next = current.next;
        current.next = nodeToInsert;
        return sortedHead;
    }


    /**
     * This class updates and then returns the last node of the
     * linked list
     * 
     * @return the tail of the node
     */
    private Node<T> updateTail() {
        Node<T> node = head;
        while (node != null && node.next != null) {
            node = node.next;
        }
        return node;
    }


    /**
     * This class returns the iterator based on the element type
     * 
     * @return iterator that iterates over the elements
     */
    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator();
    }

    /**
     * This is an iterator for the singly linked list that
     * goes through the elements in order
     */
    private class LinkedListIterator implements Iterator<T> {
        private Node<T> current;

        LinkedListIterator() {
            this.current = head;
        }


        /**
         * This class returns true when the iterator finds more elements
         * 
         * @return if there are any more elements to iterate over
         */
        @Override
        public boolean hasNext() {
            return current != null;
        }


        /**
         * This class returns the next element in the iteration
         * 
         * @return the next element in the list
         */
        @Override
        public T next() {
            T data = current.value;
            current = current.next;
            return data;
        }
    }
}
