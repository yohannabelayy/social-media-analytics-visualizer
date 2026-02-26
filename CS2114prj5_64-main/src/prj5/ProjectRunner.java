

package prj5;

import java.io.IOException;
import java.text.DecimalFormat;

// -------------------------------------------------------------------------
/**
 * This class serves as the main entry point for the project, coordinating the
 * reading of input data, processing it, and generating the appropriate output.
 * 
 * @author anoshpithawalla
 * @version May 2, 2025
 */
public class ProjectRunner
{

    // ----------------------------------------------------------
    /**
     * reads influencer data from a CSV file, processes it into a sorted linked
     * list.
     * 
     * @param args
     * @throws IOException
     */
    public static void main(String[] args)
        throws IOException
    {
        String fileToUse =
            (args.length > 0) ? args[0] : "SampleInput1_2023.csv";
        InputFileReader reader = new InputFileReader(fileToUse);
        SortedLinkedList<InfluencerInfo> allData =
            reader.getInfluencerDataList();

        boolean outputToConsole = false;
        boolean launchGUI = true;

        if (outputToConsole)
        {
            displayConsoleOutput(allData);
        }

        if (launchGUI)
        {
            new GUIDataWindow(allData);
        }
    }


    private static void displayConsoleOutput(
        SortedLinkedList<InfluencerInfo> allData)
    {
        System.out
            .println("Console Output:\n----------------------------------");
        SortedLinkedList<InfluencerInfo> q1Data = new SortedLinkedList<>();

        for (InfluencerInfo entry : allData)
        {
            if (isQ1Month(entry.getMonth()))
            {
                q1Data.add(entry);
            }
        }

        DecimalFormat formatter = new DecimalFormat("#.#");

        q1Data.sort(new ChannelNameSorter());
        System.out.println("Sorted by Channel Name:");
        for (InfluencerInfo entry : q1Data)
        {
            System.out.printf(
                "%s\ntraditional: %s\n==========\n",
                entry.getChannelName(),
                formatter.format(entry.calculateTraditionalEngagement()));
        }

        System.out.println("**********\n**********");

        q1Data.sort(new EngagementRate(true));
        System.out.println("Sorted by Reach Engagement Rate:");
        for (InfluencerInfo entry : q1Data)
        {
            double reach = entry.calculateReachEngagement();
            String result = (reach < 0) ? "N/A" : formatter.format(reach);
            System.out.printf(
                "%s\nreach: %s\n==========\n",
                entry.getChannelName(),
                result);
        }
    }


    private static boolean isQ1Month(String month)
    {
        return month.equals("January") || month.equals("February")
            || month.equals("March");
    }
}
