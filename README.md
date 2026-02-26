# social-media-analytics-visualizer

# Social Media Influencer Analytics Visualizer

A Java desktop application that parses social media influencer data from CSV files and visualizes engagement metrics as an interactive bar chart.

Built as part of CS2114 (Data Structures and Algorithms) at Virginia Tech.

---

## What It Does

- Reads influencer data (likes, comments, views, followers) from a CSV file
- Calculates Traditional Engagement Rate: (likes + comments) / followers x 100
- Calculates Reach Engagement Rate: (likes + comments) / views x 100
- Displays data as a color-coded bar chart with interactive controls
- Supports filtering by month (January, February, March, or Q1)
- Supports sorting by channel name or engagement rate

---

## Concepts Demonstrated

- Custom Generic Data Structure: built a SortedLinkedList<T> from scratch with a custom Iterator, without using Java's built-in collections
- Sorting Algorithms: implemented insertion sort in-place using the Comparator interface
- Object-Oriented Design: separated concerns across InfluencerInfo, InputFileReader, comparator classes, and GUI
- CSV File Parsing: reads and validates structured data using java.io.File and java.util.Scanner
- Java Swing GUI: built an interactive bar chart using JFrame, JPanel, and Graphics2D
- JUnit Testing: wrote unit tests for data structures and comparator logic

---

## How to Run

Requirements:
- Java JDK 17 or higher
- IntelliJ IDEA (recommended) or any Java IDE

Steps:
1. Clone the repository:
   git clone https://github.com/YOUR_USERNAME/social-media-analytics-visualizer.git

2. Open the project in IntelliJ IDEA
3. Make sure the CSV files (SampleInput1_2023.csv, etc.) are in the root project folder
4. Run ProjectRunner.java

---

## Project Structure

src/prj5/
ProjectRunner.java         - Entry point
InputFileReader.java       - CSV parser
InfluencerInfo.java        - Data model
SortedLinkedList.java      - Custom generic linked list
ChannelNameSorter.java     - Comparator: alphabetical sort
EngagementRate.java        - Comparator: engagement rate sort
GUIDataWindow.java         - Swing GUI and bar chart
*Test.java                 - JUnit test classes

---

## Authors

- Yohanna Belay
- Smaira Sanduja
- Nikhil Mummaneni
- Anosh Pithawalla

Virginia Tech, CS2114, May 2025