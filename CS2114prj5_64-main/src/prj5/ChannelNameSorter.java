
package prj5;

import java.util.Comparator;

// -------------------------------------------------------------------------
/**
 * A Comparator for InfluencerInfo objects that orders them alphabetically by
 * their channel name, ignoring case and handling nulls
 * 
 * @author anoshpithawalla
 * @version May 2, 2025
 */
public class ChannelNameSorter
    implements Comparator<InfluencerInfo>
{

    /**
     * Compares Influencer Data Objects
     * 
     * @param data1
     *            first object
     * @param data2
     *            second object
     * @return negative,0,positive number depending on if the influencer data
     *             objects are the same or not
     */
    @Override
    public int compare(InfluencerInfo data1, InfluencerInfo data2)
    {
        if (data1 == null || data1.getChannelName() == null)
        {
            return -1;
        }
        if (data2 == null || data2.getChannelName() == null)
        {
            return 1;
        }
        return data1.getChannelName()
            .compareToIgnoreCase(data2.getChannelName());
    }
}
