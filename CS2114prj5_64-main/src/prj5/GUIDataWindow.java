

package prj5;

import javax.swing.*;
import java.awt.*;
import java.text.DecimalFormat;
import java.util.Comparator;

/**
 * A Swing-based GUI window that visualizes social media influencer engagement
 * data as a bar chart. Supports filtering by month and sorting by channel name
 * or engagement rate (traditional or reach).
 *
 * @author Yohanna Belay
 * @author Smaira Sanduja
 * @author Nikhil Mummaneni
 * @author Anosh Pithawalla
 * @version May 2, 2025
 */
public class GUIDataWindow extends JFrame {

    private static final DecimalFormat FORMATTER = new DecimalFormat("#.#");
    private static final int WIDTH = 1100;
    private static final int HEIGHT = 650;
    private static final Color BACKGROUND_COLOR = new Color(30, 30, 40);
    private static final Color[] BAR_COLORS = {
            new Color(99, 179, 237),
            new Color(154, 230, 180),
            new Color(252, 176, 69),
            new Color(237, 100, 166),
            new Color(183, 148, 246)
    };

    private SortedLinkedList<InfluencerInfo> janData;
    private SortedLinkedList<InfluencerInfo> febData;
    private SortedLinkedList<InfluencerInfo> marData;
    private SortedLinkedList<InfluencerInfo> q1Data;
    private SortedLinkedList<InfluencerInfo> currentDisplay;

    private String currentEngagement = "Traditional";
    private String monthFilter = "First Quarter";
    private String sortField = "ChannelName";

    private ChartPanel chartPanel;

    /**
     * Constructs the GUI window and loads influencer data split by month.
     *
     * @param dataset the full list of influencer data to display
     */
    public GUIDataWindow(SortedLinkedList<InfluencerInfo> dataset) {
        super("Social Media Influencer Analytics");

        janData = new SortedLinkedList<>();
        febData = new SortedLinkedList<>();
        marData = new SortedLinkedList<>();
        q1Data = new SortedLinkedList<>();

        for (InfluencerInfo entry : dataset) {
            String month = entry.getMonth();
            if (month.equals("January"))
                janData.add(entry);
            if (month.equals("February"))
                febData.add(entry);
            if (month.equals("March"))
                marData.add(entry);
            if (month.equals("January") || month.equals("February")
                    || month.equals("March")) {
                q1Data.add(entry);
            }
        }

        currentDisplay = q1Data;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BACKGROUND_COLOR);

        chartPanel = new ChartPanel();
        add(chartPanel, BorderLayout.CENTER);
        add(buildNorthPanel(), BorderLayout.NORTH);
        add(buildSouthPanel(), BorderLayout.SOUTH);
        add(buildWestPanel(), BorderLayout.WEST);

        setLocationRelativeTo(null);
        setVisible(true);
        refreshChart();
    }


    /**
     * Builds the top button panel with sort and quit controls.
     *
     * @return the configured north JPanel
     */
    private JPanel buildNorthPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panel.setBackground(new Color(20, 20, 30));

        panel.add(makeButton("Sort by Channel Name", e -> {
            sortField = "ChannelName";
            refreshChart();
        }));
        panel.add(makeButton("Sort by Engagement Rate", e -> {
            sortField = "Engagement";
            refreshChart();
        }));
        panel.add(makeButton("Quit", e -> System.exit(0)));

        return panel;
    }


    /**
     * Builds the bottom button panel for filtering by month.
     *
     * @return the configured south JPanel
     */
    private JPanel buildSouthPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        panel.setBackground(new Color(20, 20, 30));

        panel.add(makeButton("January", e -> {
            currentDisplay = janData;
            monthFilter = "January";
            refreshChart();
        }));
        panel.add(makeButton("February", e -> {
            currentDisplay = febData;
            monthFilter = "February";
            refreshChart();
        }));
        panel.add(makeButton("March", e -> {
            currentDisplay = marData;
            monthFilter = "March";
            refreshChart();
        }));
        panel.add(makeButton("First Quarter", e -> {
            currentDisplay = q1Data;
            monthFilter = "First Quarter";
            refreshChart();
        }));

        return panel;
    }


    /**
     * Builds the left button panel for switching engagement type.
     *
     * @return the configured west JPanel
     */
    private JPanel buildWestPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(20, 20, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JButton tradBtn = makeButton("Traditional", e -> {
            currentEngagement = "Traditional";
            refreshChart();
        });
        JButton reachBtn = makeButton("Reach", e -> {
            currentEngagement = "Reach";
            refreshChart();
        });

        tradBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        reachBtn.setAlignmentX(Component.CENTER_ALIGNMENT);

        panel.add(Box.createVerticalGlue());
        panel.add(tradBtn);
        panel.add(Box.createVerticalStrut(10));
        panel.add(reachBtn);
        panel.add(Box.createVerticalGlue());

        return panel;
    }


    /**
     * Creates a styled JButton with the given label and action.
     *
     * @param text   the button label
     * @param action the action to perform on click
     * @return the configured JButton
     */
    private JButton makeButton(String text,
                               java.awt.event.ActionListener action) {
        JButton btn = new JButton(text);
        btn.addActionListener(action);
        btn.setBackground(new Color(60, 60, 80));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }


    /**
     * Sorts the current dataset and triggers a repaint of the chart.
     */
    private void refreshChart() {
        Comparator<InfluencerInfo> comparator = sortField.equals("ChannelName")
                ? new ChannelNameSorter()
                : new EngagementRate(currentEngagement.equals("Reach"));
        currentDisplay.sort(comparator);
        chartPanel.repaint();
    }


    /**
     * An inner JPanel subclass responsible for drawing the bar chart,
     * axis labels, and status text using the current display data.
     */
    private class ChartPanel extends JPanel {

        ChartPanel() {
            setBackground(BACKGROUND_COLOR);
        }


        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D)g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            drawStatusText(g2);

            boolean useReach = currentEngagement.equals("Reach");
            double maxVal = getMaxValue(useReach);

            if (maxVal == 0)
                return;

            int panelHeight = getHeight();
            int chartBottom = panelHeight - 80;
            int maxBarHeight = chartBottom - 60;
            double scale = maxBarHeight / maxVal;

            int barWidth = 60;
            int spacing = 40;
            int startX = 60;
            int colorIndex = 0;

            for (InfluencerInfo data : currentDisplay) {
                double value = useReach
                        ? data.calculateReachEngagement()
                        : data.calculateTraditionalEngagement();

                int barHeight = (int)(value * scale);
                int x = startX;
                int y = chartBottom - barHeight;

                // Draw bar
                Color barColor = BAR_COLORS[colorIndex % BAR_COLORS.length];
                g2.setColor(barColor);
                g2.fillRoundRect(x, y, barWidth, barHeight, 8, 8);

                // Value label above bar
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 11));
                String val = FORMATTER.format(value) + "%";
                int valX = x + (barWidth - g2.getFontMetrics().stringWidth(val))
                        / 2;
                g2.drawString(val, valX, y - 5);

                // Channel name label below bar
                g2.setFont(new Font("SansSerif", Font.PLAIN, 10));
                String name = data.getChannelName();
                int nameX = x
                        + (barWidth - g2.getFontMetrics().stringWidth(name)) / 2;
                g2.drawString(name, nameX, chartBottom + 15);

                startX += barWidth + spacing;
                colorIndex++;
            }

            // Draw baseline
            g2.setColor(new Color(100, 100, 120));
            g2.drawLine(50, chartBottom, getWidth() - 20, chartBottom);
        }


        /**
         * Finds the maximum engagement value in the current dataset.
         *
         * @param useReach whether to use reach or traditional engagement
         * @return the maximum engagement value
         */
        private double getMaxValue(boolean useReach) {
            double max = 0;
            for (InfluencerInfo data : currentDisplay) {
                double val = useReach
                        ? data.calculateReachEngagement()
                        : data.calculateTraditionalEngagement();
                if (val > max)
                    max = val;
            }
            return max;
        }


        /**
         * Draws the status text showing current month, engagement type,
         * and sort order in the top-left corner of the chart.
         *
         * @param g2 the Graphics2D context to draw on
         */
        private void drawStatusText(Graphics2D g2) {
            g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
            g2.setColor(new Color(180, 180, 200));
            g2.drawString("Month: " + monthFilter, 15, 25);
            g2.drawString("Engagement: " + currentEngagement, 15, 42);
            g2.drawString("Sorted by: " + (sortField.equals("ChannelName")
                    ? "Channel Name" : "Engagement Rate"), 15, 59);
        }
    }


    /**
     * Entry point for the application. Reads influencer data from a CSV
     * file and launches the GUI window.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            InputFileReader reader = new InputFileReader(
                    "SampleInput1_2023.csv");
            new GUIDataWindow(reader.getInfluencerDataList());
        });
    }
}