
package prj5;

// -------------------------------------------------------------------------
/**
 * A data holder for an influencer’s profile information and key performance
 * metrics.
 * 
 * @author anoshpithawalla
 * @version May 2, 2025
 */
public class InfluencerInfo {

    private String month;
    private String username;
    private String channel;
    private String region;
    private String topic;
    private int likes;
    private int posts;
    private int followers;
    private int comments;
    private int views;
    private double traditionalEngagement;
    private double reachEngagement;

    // ----------------------------------------------------------
    /**
     * Create a new InfluencerInfo object.
     * 
     * @param month
     *            The reporting month
     * @param username
     *            The influencer's username
     * @param channel
     *            The influencer's channel name
     * @param region
     *            The influencer's geographic region
     * @param topic
     *            The influencer's content topic
     * @param likes
     *            The total number of likes recieved
     * @param posts
     *            The total number of posts made
     * @param followers
     *            The total number of followers
     * @param comments
     *            The total number of comments recieved
     * @param views
     *            The total number of views recieved
     */
    public InfluencerInfo(
        String month,
        String username,
        String channel,
        String region,
        String topic,
        int likes,
        int posts,
        int followers,
        int comments,
        int views) {
        this.month = month;
        this.username = username;
        this.channel = channel;
        this.region = region;
        this.topic = topic;
        this.likes = likes;
        this.posts = posts;
        this.followers = followers;
        this.comments = comments;
        this.views = views;
        this.traditionalEngagement = calculateTraditionalEngagement();
        this.reachEngagement = calculateReachEngagement();
    }


    // ----------------------------------------------------------
    /**
     * Gets month
     * 
     * @return returns month
     */
    public String getMonth() {
        return month;
    }


    // ----------------------------------------------------------
    /**
     * Gets username
     * 
     * @return returns username
     */
    public String getUsername() {
        return username;
    }


    // ----------------------------------------------------------
    /**
     * Sets username
     * 
     * @param username
     *            sets the username
     */
    public void setUsername(String username) {
        this.username = username;
    }


    // ----------------------------------------------------------
    /**
     * Gets channel name
     * 
     * @return returns channel name
     */
    public String getChannelName() {
        return channel;
    }


    // ----------------------------------------------------------
    /**
     * Sets channel name
     * 
     * @param channel1
     *            sets channel name
     */
    public void setChannelName(String channel1) {
        this.channel = channel1;
    }


    // ----------------------------------------------------------
    /**
     * Gets country
     * 
     * @return returns country
     */
    public String getCountry() {
        return region;
    }


    // ----------------------------------------------------------
    /**
     * Sets the country
     * 
     * @param region1
     *            is the string region
     */
    public void setCountry(String region1) {
        this.region = region1;
    }


    // ----------------------------------------------------------
    /**
     * Gets main topic
     * 
     * @return returns main topic
     */
    public String getMainTopic() {
        return topic;
    }


    // ----------------------------------------------------------
    /**
     * Sets main topic
     * 
     * @param topic1
     *            sets the topic
     */
    public void setMainTopic(String topic1) {
        this.topic = topic1;
    }


    // ----------------------------------------------------------
    /**
     * Gets likes
     * 
     * @return returns the number of likes
     */
    public int getLikes() {
        return likes;
    }


    // ----------------------------------------------------------
    /**
     * Sets likes
     * 
     * @param likes
     *            The number of likes on a post
     */
    public void setLikes(int likes) {
        this.likes = likes;
    }


    // ----------------------------------------------------------
    /**
     * Gets posts
     * 
     * @return returns post
     */
    public int getPosts() {
        return posts;
    }


    // ----------------------------------------------------------
    /**
     * Is the number of posts
     * 
     * @param posts
     *            The number of posts
     */
    public void setPosts(int posts) {
        this.posts = posts;
    }


    // ----------------------------------------------------------
    /**
     * Gets followers
     * 
     * @return returns followers
     */
    public int getFollowers() {
        return followers;
    }


    // ----------------------------------------------------------
    /**
     * Sets followers
     * 
     * @param followers
     *            The number of followers
     */
    public void setFollowers(int followers) {
        this.followers = followers;
    }


    // ----------------------------------------------------------
    /**
     * Gets comments
     * 
     * @return returns comments
     */
    public int getComments() {
        return comments;
    }


    // ----------------------------------------------------------
    /**
     * Sets comments
     * 
     * @param comments
     *            The number of comments
     */
    public void setComments(int comments) {
        this.comments = comments;
    }


    // ----------------------------------------------------------
    /**
     * Gets views
     * 
     * @return returns views
     */
    public int getViews() {
        return views;
    }


    // ----------------------------------------------------------
    /**
     * Sets views
     * 
     * @param views
     *            The number of views
     */
    public void setViews(int views) {
        this.views = views;
    }


    // ----------------------------------------------------------
    /**
     * Gets traditional engagement
     * 
     * @return returns tradional engagement
     */
    public double getTradEng() {
        return traditionalEngagement;
    }


    // ----------------------------------------------------------
    /**
     * Sets tradional engagement
     * 
     * @param traditionalEngagement1
     *            Is the tradional engagement rate
     */
    public void setTradEng(double traditionalEngagement1) {
        this.traditionalEngagement = traditionalEngagement1;
    }


    // ----------------------------------------------------------
    /**
     * Gets reach engagement
     * 
     * @return returns reach engagement rate
     */
    public double getReachEng() {
        return reachEngagement;
    }


    // ----------------------------------------------------------
    /**
     * Sets reach engagement
     * 
     * @param reachEngagement1
     *            Is the reach engagement rate
     */
    public void setReachEng(double reachEngagement1) {
        this.reachEngagement = reachEngagement1;
    }


    // ----------------------------------------------------------
    /**
     * Calculates traditional engagement
     * 
     * @return returns engagement
     */
    public double calculateTraditionalEngagement() {
        if (followers == 0) {
            return 0.0;
        }
        return ((double)(comments + likes) / followers) * 100;
    }


    // ----------------------------------------------------------
    /**
     * Calculates reach engagement
     * 
     * @return returns engagement
     */
    public double calculateReachEngagement() {
        if (views == 0) {
            return 0.0;
        }
        return ((double)(comments + likes) / views) * 100;
    }


    /**
     * This class returns a string representation of the infleuncer info
     * 
     * @return a string representation of influencer info
     */
    @Override
    public String toString() {
        return String.format(
            "Month: %s | User: %s | Channel: %s | Region: %s | Topic: %s | "
                + "Likes: %d | Posts: %d | Followers: %d | Comments: %d | Views: %d",
            month, username, channel, region, topic, likes, posts, followers,
            comments, views);
    }


    /**
     * This class checks to see if the infleucner info is equl to another object
     * 
     * @param obj
     *            the object that is compared
     * @return the comparaison of objects
     */
    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof InfluencerInfo)) {
            return false;
        }

        InfluencerInfo other = (InfluencerInfo)obj;

        if (this.username == null) {
            return other.username == null;
        }

        return this.username.equals(other.username);
    }


    /**
     * This class creates a deep copy of the infleuncer info object
     * 
     * @return a clone of the object with the same values
     */
    public InfluencerInfo clone() {
        return new InfluencerInfo(this.month, this.username, this.channel,
            this.region, this.topic, this.likes, this.posts, this.followers,
            this.comments, this.views);
    }
}
