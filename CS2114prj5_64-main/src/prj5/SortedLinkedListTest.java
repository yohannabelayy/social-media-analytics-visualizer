
package prj5;

import java.util.Comparator;
import java.util.List;
import java.util.Arrays;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * This class tests the sorted linked list
 */
public class SortedLinkedListTest{

    private SortedLinkedList<Integer> list;

    /**
     * This sets up the test class
     */
    public void setUp() {
        list = new SortedLinkedList<>();
    }


    /**
     * This tests the add method
     */

    public void testAdd() {
        list.add(3);
        list.add(1);
        list.add(2);

        List<Integer> result = list.toList();
        assertEquals(Arrays.asList(3, 1, 2), result);
    }


    /**
     * This test the sort method
     */
    public void testSort() {
        list.add(5);
        list.add(2);
        list.add(8);

        list.sort(Comparator.naturalOrder());

        List<Integer> result = list.toList();
        assertEquals(Arrays.asList(2, 5, 8), result);
    }


    /**
     * This test the empty list
     */
    public void testEmptyList() {
        assertTrue(list.toList().isEmpty());
    }


    /**
     * This tests the sort with only one element
     */
    public void testOneElementSort() {
        SortedLinkedList<String> list = new SortedLinkedList<>();
        list.add("one");

        list.sort(Comparator.naturalOrder());

        assertEquals(Arrays.asList("one"), list.toList());
    }


    /**
     * This class tests for already sorted lists
     */
    public void testSorted() {
        list.add(1);
        list.add(2);
        list.add(3);
        list.sort(Comparator.naturalOrder());
        assertEquals(Arrays.asList(1, 2, 3), list.toList());
    }


    /**
     * This class test for reverse sort
     */
    public void testReverseSorted() {
        list.add(5);
        list.add(3);
        list.add(1);
        list.sort(Comparator.naturalOrder());
        assertEquals(Arrays.asList(1, 3, 5), list.toList());
    }


    /**
     * This class sorts with duplicate values
     */
    public void testSortWithDuplicates() {
        list.add(3);
        list.add(1);
        list.add(3);
        list.sort(Comparator.naturalOrder());
        assertEquals(Arrays.asList(1, 3, 3), list.toList());
    }


    /**
     * This tests the iterator by using a for loop
     */
    public void testIterator() {
        list.add(5);
        list.add(2);
        list.sort(Comparator.naturalOrder());
        StringBuilder result = new StringBuilder();
        for (Integer i : list) {
            result.append(i).append(" ");
        }
        assertEquals("2 5 ", result.toString());
    }

}
