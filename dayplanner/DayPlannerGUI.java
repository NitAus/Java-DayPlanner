package dayplanner;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

import javax.swing.*;

/**
 * A graphical user interface for the DayPlanner application.
 */
public class DayPlannerGUI extends JFrame {

    /** The DayPlanner instance used to manage activities. */
    private final DayPlanner planner;

    /** The name of the file to load/save activities. */
    private final String fileName;

    /** The CardLayout used to switch between different screens. */
    private final CardLayout cards = new CardLayout();

    /** The main panel that holds different screens. */
    private final JPanel screens = new JPanel(cards);

    /** The components for adding activities. */
    private final JComboBox<String> addType = new JComboBox<>(new String[] { "home", "school", "other" });

    /** The title input field for adding activities. */
    private final JTextField addTitle = new JTextField(24);
    /** The start time input field for adding activities. */
    private final JTextField addStart = new JTextField(24);
    /** The end time input field for adding activities. */
    private final JTextField addEnd = new JTextField(24);
    /** The comment input field for adding activities. */
    private final JTextField addComment = new JTextField(24);
    /** The location input field for adding "other" activities. */
    private final JTextField addLocation = new JTextField(24);

    /** The label for the location field in the add activity form. */
    private final JLabel locationLabel = new JLabel("Location:");
    /** The text area for displaying messages to the user. */
    private final JTextArea messages = makeOutputArea();

    // Search activity components

    /** The components for searching activities. */
    private final JComboBox<String> searchType = new JComboBox<>(
            new String[] { "Search All", "home", "school", "other" });

    /** The title input field for searching activities. */
    private final JTextField searchTitle = new JTextField(24);
    /** The start time input field for searching activities. */
    private final JTextField searchStart = new JTextField(24);
    /** The end time input field for searching activities. */
    private final JTextField searchEnd = new JTextField(24);

    /** The text area for displaying search results. */
    private final JTextArea searchResults = makeOutputArea();

    /**
     * Creates a new DayPlannerGUI with the specified planner and file name.
     *
     * @param planner  The DayPlanner instance
     * @param fileName The name of the file to load/save activities
     */
    public DayPlannerGUI(DayPlanner planner, String fileName) {

        super("DayPlanner");

        this.planner = planner;
        this.fileName = fileName;

        // Set up the main window
        setSize(650, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        // Handle window closing event to save activities before exiting
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                quit();
            }
        });

        // Commands menu
        JMenuBar menuBar = new JMenuBar();
        JMenu commands = new JMenu("Commands");

        JMenuItem add = new JMenuItem("Add");
        JMenuItem search = new JMenuItem("Search");
        JMenuItem quit = new JMenuItem("Quit");

        add.addActionListener(event -> cards.show(screens, "add"));
        search.addActionListener(event -> cards.show(screens, "search"));
        quit.addActionListener(event -> quit());

        commands.add(add);
        commands.add(search);
        commands.add(quit);

        menuBar.add(commands);
        setJMenuBar(menuBar);

        // Welcome screen
        JPanel welcome = new JPanel(new BorderLayout());

        JTextArea welcomeText = new JTextArea(
                "Welcome to DayPlanner.\n\n" + "Choose a command from the Commands menu above for\n"
                        + "adding an activity, searching activities, or quitting the program.");

        welcomeText.setEditable(false);
        welcomeText.setOpaque(false);
        welcomeText.setBorder(
                BorderFactory.createEmptyBorder(90, 25, 20, 20));

        welcome.add(welcomeText, BorderLayout.CENTER);

        // Add screens
        screens.add(welcome, "welcome");
        screens.add(createAddPanel(), "add");
        screens.add(createSearchPanel(), "search");

        setContentPane(screens);
        cards.show(screens, "welcome");
    }

    /**
     * Creates a non-editable text area for output.
     *
     * @return A JTextArea configured for output
     */

    private static JTextArea makeOutputArea() {
        // Create a non-editable text area for output
        JTextArea output = new JTextArea(8, 40);
        output.setEditable(false);
        output.setLineWrap(false);
        return output;
    }

    /**
     * Creates a panel for adding activities.
     *
     * @return A JPanel containing the add activity form and buttons
     */
    private JPanel createAddPanel() {

        // Create a form panel with GridBagLayout
        JPanel form = new JPanel(new GridBagLayout());

        form.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));

        int row = 0;

        // Add fields for activity type, title, start time, end time, comment, and
        // location
        addField(form, row++, "Type:", addType);
        addField(form, row++, "Title:", addTitle);

        addField(form, row++, "Starting time (year, month, day, hour, minute):", addStart);

        addField(form, row++, "Ending time (year, month, day, hour, minute):", addEnd);

        addField(form, row++, "Comment:", addComment);
        addField(form, row++, locationLabel, addLocation);

        // Show location only for other activity
        addType.addActionListener(event -> updateLocationVisibility());

        updateLocationVisibility();

        JPanel buttons = new JPanel(new GridBagLayout());

        GridBagConstraints b = new GridBagConstraints();

        b.gridx = 0;
        b.gridy = 0;
        b.insets = new Insets(20, 10, 65, 10);

        // Create Reset button for clearing the add activity form
        JButton resetButton = new JButton("Reset");

        resetButton.addActionListener(event -> resetAdd());

        buttons.add(resetButton, b);

        b.gridy = 1;
        b.insets = new Insets(0, 10, 0, 10);

        // Create Enter button for adding the activity
        JButton addButton = new JButton("Enter");

        addButton.addActionListener(event -> addActivity());

        buttons.add(addButton, b);

        return makePage("Adding an activity:", form, buttons, "Messages:", messages);
    }

    /**
     * Creates a panel for searching activities.
     *
     * @return A JPanel containing the search form and results
     */
    private JPanel createSearchPanel() {

        JPanel form = new JPanel(new GridBagLayout());

        // Set an empty border around the form for spacing
        form.setBorder(
                BorderFactory.createEmptyBorder(12, 15, 12, 15));

        int row = 0;

        // Add fields for activity type, title, start time, and end time
        addField(form, row++, "Type:", searchType);
        addField(form, row++, "Title:", searchTitle);

        addField(form, row++, "Starting time (year, month, day, hour, minute):",
                searchStart);

        addField(form, row++, "Ending time (year, month, day, hour, minute):", searchEnd);

        // Create a panel for the Reset and Enter buttons
        JPanel buttons = new JPanel(new GridBagLayout());

        GridBagConstraints b = new GridBagConstraints();

        b.gridx = 0;
        b.gridy = 0;
        b.insets = new Insets(20, 10, 65, 10);

        JButton resetButton = new JButton("Reset");

        resetButton.addActionListener(event -> resetSearch());

        buttons.add(resetButton, b);

        b.gridy = 1;
        b.insets = new Insets(0, 10, 0, 10);

        // Create Enter button for searching activities
        JButton searchButton = new JButton("Enter");

        searchButton.addActionListener(event -> searchActivities());

        buttons.add(searchButton, b);

        return makePage("Searching activities:", form, buttons, "Search Results:", searchResults);
    }

    /**
     * Creates a page layout with a heading, form, buttons, and output area.
     *
     * @param heading       The heading text
     * @param form          The form panel
     * @param buttons       The buttons panel
     * @param outputHeading The output area heading
     * @param output        The output text area
     * @return A JPanel containing the complete page layout
     */
    private static JPanel makePage(String heading, JPanel form,
            JPanel buttons,
            String outputHeading,
            JTextArea output) {

        // Create the main panel with BorderLayout
        JPanel main = new JPanel(new BorderLayout());

        JLabel headingLabel = new JLabel(heading);

        // Set an empty border around the heading for spacing
        headingLabel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 0, 0));

        main.add(headingLabel, BorderLayout.NORTH);

        JPanel top = new JPanel(new BorderLayout());

        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.EAST);

        main.add(top, BorderLayout.CENTER);

        // Create the bottom panel for output messages
        JPanel bottom = new JPanel(new BorderLayout(0, 5));

        bottom.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createEtchedBorder(),
                        BorderFactory.createEmptyBorder(8, 12, 12, 12)));

        bottom.add(new JLabel(outputHeading), BorderLayout.NORTH);

        // Create a scroll pane for the output area
        JScrollPane scrollPane = new JScrollPane(output, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        bottom.add(scrollPane, BorderLayout.CENTER);

        bottom.setPreferredSize(new java.awt.Dimension(600, 205));

        main.add(bottom, BorderLayout.SOUTH);

        return main;
    }

    /**
     * Adds a label and field to the specified panel at the given row.
     *
     * @param panel The panel to add the components to
     * @param row   The row index for placement
     * @param name  The label text
     * @param field The input field component
     */
    private static void addField(JPanel panel, int row, String name, java.awt.Component field) {

        // Create a JLabel for the field name
        addField(panel, row, new JLabel(name), field);
    }

    /**
     * Adds a label and field to the specified panel at the given row.
     *
     * @param panel The panel to add the components to
     * @param row   The row index for placement
     * @param label The JLabel component
     * @param field The input field component
     */
    private static void addField(JPanel panel, int row, JLabel label, java.awt.Component field) {

        // Set up GridBagConstraints for layout
        GridBagConstraints c = new GridBagConstraints();

        c.gridx = 0;
        c.gridy = row * 2;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(7, 0, 2, 5);

        // Add the label to the panel
        panel.add(label, c);

        c.gridy = row * 2 + 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(0, 0, 4, 5);

        panel.add(field, c);
    }

    /**
     * Updates the visibility of the location field based on the selected activity
     * type.
     */

    private void updateLocationVisibility() {

        // Show the location field only for "other" activity type
        boolean show = "other".equals(addType.getSelectedItem());

        locationLabel.setVisible(show);
        addLocation.setVisible(show);

        if (!show) {
            addLocation.setText("");
        }
    }

    /**
     * Clears all Add Activity fields.
     */

    private void resetAdd() {

        addTitle.setText("");
        addStart.setText("");
        addEnd.setText("");
        addComment.setText("");
        addLocation.setText("");

        messages.setText("");
    }

    /**
     * Clears all Search Activity fields.
     */
    private void resetSearch() {

        searchTitle.setText("");
        searchStart.setText("");
        searchEnd.setText("");

        searchResults.setText("");
    }

    /**
     * Reads a time from the input string. If the input is empty and optional is
     * true, returns null.
     *
     * @param input    The input string containing the time
     * @param optional Whether the time is optional
     * @return A Time object or null if optional and input is empty
     * @throws IllegalArgumentException If the input format is invalid
     */
    private Time readTime(String input, boolean optional) {

        if (input.trim().isEmpty() && optional) {
            return null;
        }

        // Split the input string into parts using commas, colons, slashes, or
        // whitespace as delimiters
        String[] parts = input.trim().split("[,/:\\s]+");

        if (parts.length != 5) {
            throw new IllegalArgumentException("Enter time as: year, month, day, hour, minute");
        }

        // Parse the parts into integers and create a Time object
        try {

            return new Time(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]),
                    Integer.parseInt(parts[3]), Integer.parseInt(parts[4]));

        } catch (NumberFormatException exception) {

            throw new IllegalArgumentException("Time values must be integers.");
        }
    }

    /**
     * Adds an activity from the GUI fields.
     */
    private void addActivity() {

        // Read the input fields and create a new activity
        try {

            Time start = readTime(addStart.getText(), false);
            Time end = readTime(addEnd.getText(), false);

            Activity activity = planner.addActivityFromGUI((String) addType.getSelectedItem(), addTitle.getText(),
                    start, end, addComment.getText(), addLocation.getText());
            messages.setText("Activity added successfully.\n\n" + activity.toString());

        } catch (IllegalArgumentException exception) {

            messages.setText("Error: " + exception.getMessage());
        }
    }

    /**
     * Searches for activities based on the GUI fields.
     */
    private void searchActivities() {

        // Read the input fields and perform the search
        try {

            Time start = readTime(searchStart.getText(), true);
            Time end = readTime(searchEnd.getText(), true);

            // Determine the selected activity type for searching
            String type = searchType.getSelectedIndex() == 0
                    ? ""
                    : (String) searchType.getSelectedItem();

            searchResults.setText(planner.searchActivitiesFromGUI(type, searchTitle.getText(), start, end));

            searchResults.setCaretPosition(0);

        } catch (IllegalArgumentException exception) {

            searchResults.setText("Error: " + exception.getMessage());
        }
    }

    /**
     * Saves the activities to the file and exits the application.
     */
    private void quit() {

        if (planner.saveFile(fileName)) {
            dispose();
            System.exit(0);
        }
    }

    /**
     * The main method to launch the DayPlanner GUI application.
     *
     * @param args Command-line arguments (optional filename)
     */
    public static void main(String[] args) {

        final String filename;

        // Determine the filename from command-line arguments or use default
        if (args.length > 0) {
            filename = args[0];
        } else {
            filename = "activities.txt";
        }

        // Launch the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {

            // Check if a specified file exists
            if (args.length > 0) {

                File file = new File(filename);

                if (!file.isFile()) {
                    JOptionPane.showMessageDialog(null, "File not found: " + filename, "File Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            // Create a DayPlanner instance and load activities from the file
            DayPlanner planner = new DayPlanner();

            planner.loadFile(filename);

            // Create and display the GUI
            DayPlannerGUI gui = new DayPlannerGUI(planner, filename);
            gui.setVisible(true);
        });
    }

}
