

package prj5;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * This tests the egnagement rate class
 * 
 * @author Yohanna Belay
 * @version 05/02/2025
 */
public class EngagementRateTest{

    // ----------------------------------------------------------
    /**
     * Tests that the EngagementRate comparator returns a negative value when
     * comparing two influencers by traditional engagement
     */
    public void testCompareTraditionalEngagement() {
        InfluencerInfo a = new InfluencerInfo("January", "user1", "Channel1",
            "US", "Music", 200, 5, 400, 100, 1000);
        InfluencerInfo b = new InfluencerInfo("January", "user2", "Channel2",
            "France", "Food", 100, 5, 500, 50, 1000);

        EngagementRate comparator = new EngagementRate(false);
        int result = comparator.compare(a, b);

        assertTrue(result < 0);

    }


    /**
     * This tests the comparator for reach enagement
     */
    public void testCompareReachEngagement() {
        InfluencerInfo a = new InfluencerInfo("January", "user1", "Channel1",
            "US", "Music", 200, 5, 400, 100, 1000);
        InfluencerInfo b = new InfluencerInfo("January", "user2", "Channel2",
            "France", "Food", 100, 5, 500, 50, 1000);

        EngagementRate comparator = new EngagementRate(true);
        int result = comparator.compare(a, b);

        assertTrue(result < 0);
    }


    /**
     * This tests the compartors when having equal rates
     */
    public void testCompareEqual() {
        InfluencerInfo a = new InfluencerInfo("January", "user1", "Channel1",
            "US", "Music", 100, 1, 500, 50, 1000);
        InfluencerInfo b = new InfluencerInfo("January", "user2", "Channel2",
            "US", "Music", 100, 1, 500, 50, 1000);

        EngagementRate comparator = new EngagementRate(true);
        assertEquals(0, comparator.compare(a, b));
    }


    /**
     * This tests the comparator when its null inputs
     */
    public void testNull() {
        EngagementRate comparator = new EngagementRate(true);
        assertEquals(0, comparator.compare(null, null));
    }


    /**
     * This tests the comparator when one input is null and the other is not
     */
    public void testNull2() {
        InfluencerInfo a = new InfluencerInfo("January", "user1", "Channel1",
            "US", "Music", 100, 1, 500, 50, 1000);

        EngagementRate comparator = new EngagementRate(true);
        assertEquals(0, comparator.compare(a, null));
        assertEquals(0, comparator.compare(null, a));
    }


    /**
     * This tests the negative enagement rates
     */
    public void testNegativeEngagementRates() {
        InfluencerInfo a = new InfluencerInfo("January", "user1", "channel1",
            "US", "Music", -100, -2, 500, -50, 1000);
        InfluencerInfo b = new InfluencerInfo("January", "user2", "channel2",
            "US", "Music", 100, 2, 500, 50, 1000);

        EngagementRate comparator = new EngagementRate(false);
        assertEquals(1, comparator.compare(a, b));
    }


    /**
     * This tests when both rates are negative
     */
    public void testNegativeRates() {
        InfluencerInfo a = new InfluencerInfo("January", "user1", "channel1",
            "US", "Music", -100, -2, 500, -50, 1000);
        InfluencerInfo b = new InfluencerInfo("January", "user2", "channel2",
            "US", "Music", -100, -2, 500, -50, 1000);

        EngagementRate comparator = new EngagementRate(false);
        assertEquals(0, comparator.compare(a, b));
    }


    /**
     * This is an edge case testing for when b rate is negative
     */
    public void testBRateNegative() {
        InfluencerInfo a = new InfluencerInfo("January", "user1", "channel1",
            "US", "Music", 100, 2, 500, 50, 1000);
        InfluencerInfo b = new InfluencerInfo("January", "user2", "channel2",
            "US", "Music", -100, -2, 500, -50, 1000);

        EngagementRate comparator = new EngagementRate(false);
        assertEquals(-1, comparator.compare(a, b));
    }

}
