
package prj5;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Responsible for reading influencer data from a CSV file and storing it into a
 * GeneralLinkedList.
 * 
 * @version Nov 20, 2024
 */
public class InputFileReader
{

    private final SortedLinkedList<InfluencerInfo> influencers;

    // ----------------------------------------------------------
    /**
     * Constructs an InputFileReader and loads influencer data from the given
     * file.
     * 
     * @param fileName
     */
    public InputFileReader(String fileName)
    {
        influencers = new SortedLinkedList<>();
        loadFromFile(fileName);
    }


    // ----------------------------------------------------------
    /**
     * Returns the sorted of influencer data
     * 
     * @return a sorted linked list
     */
    public SortedLinkedList<InfluencerInfo> getInfluencerDataList()
    {
        return influencers;
    }

/**
 * This adds the infleuncer data from the CSV file 
 * @param fileName is the name of the file to read from 
 */
    private void loadFromFile(String fileName)
    {
        System.out.println(new File(".").getAbsolutePath());
        Scanner fileScanner = null;
        try {
            fileScanner = new Scanner(new File(fileName));
        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Unable to read file: " + fileName);
        }



        if (fileScanner.hasNextLine())
        {
            fileScanner.nextLine(); // Skip header
        }

        while (fileScanner.hasNextLine())
        {
            String line = fileScanner.nextLine().replaceAll(" ", "");
            String[] tokens = line.split(",");

            if (tokens.length < 10 || !isRecognizedMonth(tokens[0]))
            {
                continue;
            }

            InfluencerInfo entry = new InfluencerInfo(
                tokens[0],
                tokens[1],
                tokens[2],
                tokens[3],
                tokens[4],
                parseInt(tokens[5]),
                parseInt(tokens[6]),
                parseInt(tokens[7]),
                parseInt(tokens[8]),
                parseInt(tokens[9]));

            influencers.add(entry);
        }

        fileScanner.close();
    }

/**
 * This class checks whether the given month string is one of the 
 * months in the list 
 * @param month the month that is chekced 
 * @return the month if it is correct 
 */
    private boolean isRecognizedMonth(String month)
    {
        return month.equals("January") || month.equals("February")
            || month.equals("March");
    }

/**
 * This parses a string into an integer and returns 0 if the string can't be parsed 
 * @param value the string to parse
 * @return the parsed value
 */
    private int parseInt(String value)
    {
        try
        {
            return Integer.parseInt(value);
        }
        catch (NumberFormatException e)
        {
            return 0;
        }
    }
}
