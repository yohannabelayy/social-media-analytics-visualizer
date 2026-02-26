// Virginia Tech Honor Code Pledge:
//
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of
// those who do.
// -- Smaira Sanduja
// -- Yohanna Belay
// -- Nikhil Mummaneni
// -- Anosh Pithawalla

package prj5;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Test class for ChannelNameSorter.
 * 
 * @author Nikhil Mummaneni
 * @version May 2, 2025
 */
public class ChannelNameSorterTest {

    private ChannelNameSorter sorter;
    private InfluencerInfo infoA;
    private InfluencerInfo infoB;
    private InfluencerInfo nullName;
    private InfluencerInfo nullObject;

    /**
     * Sets up test cases.
     */
    public void setUp() {
        sorter = new ChannelNameSorter();

        infoA = new InfluencerInfo("January", "user1", "Alpha", "US", "Tech",
            10, 2, 100, 5, 200);
        infoB = new InfluencerInfo("January", "user2", "beta", "US", "Food", 15,
            3, 150, 8, 300);
        nullName = new InfluencerInfo("January", "user3", null, "US", "Gaming",
            12, 1, 90, 3, 180);
        nullObject = null;
    }


    /**
     * Tests compare method alphabetically
     */
    public void testCompareAlphabetical() {
        assertTrue(sorter.compare(infoA, infoB) < 0);
        assertTrue(sorter.compare(infoB, infoA) > 0);

        InfluencerInfo copyA = new InfluencerInfo("January", "user4", "ALPHA",
            "US", "Tech", 8, 1, 95, 2, 210);
        assertEquals(0, sorter.compare(infoA, copyA));
    }


    /**
     * Tests what happens if there is a null
     */
    public void testCompareNulls() {
        assertEquals(-1, sorter.compare(nullObject, infoA));
        assertEquals(1, sorter.compare(infoA, nullObject));
        assertEquals(-1, sorter.compare(nullName, infoA));
        assertEquals(1, sorter.compare(infoA, nullName));
    }
}
