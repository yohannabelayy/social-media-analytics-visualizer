

package prj5;

import java.util.Comparator;

// -------------------------------------------------------------------------
/**
 * A Comparator for InfluencerInfo objects that sorts them by engagement or
 * reach rate
 * 
 * @author anoshpithawalla
 * @version May 2, 2025
 */
public class EngagementRate
    implements Comparator<InfluencerInfo>
{

    private final boolean useReachRate;

    /**
     * Constructs an EngagementComparator.
     * 
     * @param useReachRate - user reach rate
     */
    public EngagementRate(boolean useReachRate)
    {
        this.useReachRate = useReachRate;
    }


    /**
     * Compares two InfluencerData objects 
     * 
     * @param a
     *            the first InfluencerData
     * @param b
     *            the second InfluencerData
     * @return a negative number if a > b, positive if a < b, or 0 if equal
     */
    @Override
    public int compare(InfluencerInfo a, InfluencerInfo b)
    {
        if (a == null || b == null)
        {
            return 0;
        }

        double aRate;
        double bRate;

        if (useReachRate)
        {
            aRate = a.calculateReachEngagement();
            bRate = b.calculateReachEngagement();
        }
        else
        {
            aRate = a.calculateTraditionalEngagement();
            bRate = b.calculateTraditionalEngagement();
        }

        if (aRate < 0 && bRate < 0)
        {
            return 0;
        }
        else if (aRate < 0)
        {
            return 1;
        }
        else if (bRate < 0)
        {
            return -1;
        }

        return Double.compare(bRate, aRate);
    }

}
