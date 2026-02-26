
package prj5;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * This test for the InfluencerInfo class
 * 
 * @author Yohanna Belay
 * @version 05/2/2025
 */
public class InfluencerInfoTest {
    private InfluencerInfo influencer;

    /**
     * This class sets up the test class
     */
    public void setUp() {
        influencer = new InfluencerInfo("January", "user1", "channel1", "US",
            "Education", 100, 10, 10000, 80, 20000);

    }


    /**
     * This tests the getters
     */
    public void testGetters() {
        assertEquals("January", influencer.getMonth());
        assertEquals("user1", influencer.getUsername());
        assertEquals("channel1", influencer.getChannelName());
        assertEquals("US", influencer.getCountry());
        assertEquals("Education", influencer.getMainTopic());
        assertEquals(100, influencer.getLikes());
        assertEquals(10, influencer.getPosts());
        assertEquals(10000, influencer.getFollowers());
        assertEquals(80, influencer.getComments());
        assertEquals(20000, influencer.getViews());
    }


    /**
     * This tests all the setter methods
     */

    public void testSetters() {
        influencer.setUsername("newUser");
        assertEquals("newUser", influencer.getUsername());

        influencer.setChannelName("NewChannel");
        assertEquals("NewChannel", influencer.getChannelName());

        influencer.setCountry("France");
        assertEquals("France", influencer.getCountry());

        influencer.setMainTopic("Education");
        assertEquals("Education", influencer.getMainTopic());

        influencer.setLikes(100);
        assertEquals(100, influencer.getLikes());

        influencer.setPosts(10);
        assertEquals(10, influencer.getPosts());

        influencer.setFollowers(6000);
        assertEquals(6000, influencer.getFollowers());

        influencer.setComments(60);
        assertEquals(60, influencer.getComments());

        influencer.setViews(25000);
        assertEquals(25000, influencer.getViews());

        influencer.setUsername("newName");
        assertEquals("newName", influencer.getUsername());
    }


    /**
     * This tests the clone method
     */
    public void testClone() {
        InfluencerInfo copy = influencer.clone();
        assertEquals(influencer.getUsername(), copy.getUsername());
        assertEquals(influencer.getChannelName(), copy.getChannelName());
        assertEquals(influencer.toString(), copy.toString());
    }


    /**
     * This tests the equals method
     */

    public void testEquals() {
        assertFalse(influencer.equals(null));

        InfluencerInfo firstUser = new InfluencerInfo("February", "user1",
            "OtherChannel", "Ethiopia", "Music", 10, 2, 100, 1, 1000);
        assertTrue(influencer.equals(firstUser));

        InfluencerInfo secondUser = new InfluencerInfo("February",
            "anotherUser", "OtherChannel", "Ethiopia", "Music", 10, 2, 100, 1,
            1000);
        assertFalse(influencer.equals(secondUser));

    }


    /**
     * This tests the toString method
     */
    public void testToString() {
        String output = influencer.toString();
        assertTrue(output.contains("Month: January"));
        assertTrue(output.contains("User: user1"));
        assertTrue(output.contains("Channel: channel1"));
    }

}
