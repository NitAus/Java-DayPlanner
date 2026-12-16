package dayplanner;

import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import javax.swing.JOptionPane;

/**
 * The DayPlanner class allows users to add and search for activities.
 */
public class DayPlanner {

    private ArrayList<Activity> allActivities = new ArrayList<>();

    private HashMap<String, ArrayList<Integer>> titleIndex = new HashMap<>();

    private boolean loadFailed = false;

    /**
     * Adds the activity to the title index for keyword searching.
     * 
     * @param activity The activity to add to the index
     * @param position The position of the activity in the allActivities list
     */

    public void addToIndex(Activity activity, int position) {

        // Split the title into words, convert to lowercase
        String[] words = activity.getTitle().toLowerCase().split("[^a-z0-9]+");

        // Add each word to the title index
        for (String word : words) {

            if (word.isEmpty()) {
                continue;
            }

            if (!titleIndex.containsKey(word)) {
                titleIndex.put(word, new ArrayList<Integer>());
            }

            if (!titleIndex.get(word).contains(position)) {
                titleIndex.get(word).add(position);
            }
        }
    }

    /**
     * Checks if the activity's time range matches the search time range.
     * 
     * @param activityStart The start time of the activity
     * @param activityEnd   The end time of the activity
     * @param searchStart   The start time of the search range (can be null)
     * @param searchEnd     The end time of the search range (can be null)
     * @return true if the activity's time range matches the search range, false
     *         otherwise
     */
    public boolean timeMatch(Time activityStart, Time activityEnd, Time searchStart, Time searchEnd) {

        // If both searchStart and searchEnd are null, match all activities
        if (searchStart != null) {

            if (activityStart.compareTo(searchStart) < 0) {
                return false;
            }
        }

        // If searchEnd is not null, check if the activity's end time is after the
        // search end time
        if (searchEnd != null) {

            if (activityEnd.compareTo(searchEnd) > 0) {
                return false;
            }
        }

        return true;
    }

    /**
     * Loads activities from a file and adds them to the planner.
     * 
     * @param fileName The name of the file to load activities from
     */

    public void loadFile(String fileName) {

        // If no filename is provided, start with an empty planner

        if (fileName == null || fileName.isBlank()) {
            System.out.println("No filename specified. Starting empty noticeboard.");
            return;
        }

        // Try to read the file and load activities
        try (Scanner fileInput = new Scanner(new File(fileName))) {
            while (fileInput.hasNextLine()) {
                String line = fileInput.nextLine().trim();

                if (line.isEmpty()) {
                    continue;
                }

                String type = getFileValue(line, "type");
                String title = getFileValue(fileInput.nextLine(), "title");
                String start = getFileValue(fileInput.nextLine(), "start");
                String end = getFileValue(fileInput.nextLine(), "end");
                String comment = getFileValue(fileInput.nextLine(), "comment");

                Time startTime = parseTime(start);
                Time endTime = parseTime(end);

                String location = null;

                // If the activity type is "other", read the location from the file
                if (type.equalsIgnoreCase("other")) {
                    location = getFileValue(fileInput.nextLine(), "location");
                }

                if (title.isBlank()) {
                    throw new IllegalArgumentException(
                            "Invalid title in activity file");
                }

                if (startTime == null || endTime == null
                        || startTime.compareTo(endTime) >= 0) {
                    throw new IllegalArgumentException(
                            "Invalid activity time in file");
                }

                // Create the appropriate activity object based on the type and add it to the
                // list
                if (type.equalsIgnoreCase("home")) {

                    HomeActivity home = new HomeActivity(title, startTime, endTime, comment);

                    allActivities.add(home);
                    addToIndex(home, allActivities.size() - 1);

                } else if (type.equalsIgnoreCase("other")) {

                    OtherActivity other = new OtherActivity(title, startTime, endTime, comment,
                            location);

                    allActivities.add(other);
                    addToIndex(other, allActivities.size() - 1);
                } else if (type.equalsIgnoreCase("school")) {

                    SchoolActivity school = new SchoolActivity(title, startTime, endTime, comment);

                    allActivities.add(school);
                    addToIndex(school, allActivities.size() - 1);
                } else {
                    throw new IllegalArgumentException(
                            "Invalid activity type: " + type);
                }

            }
            // Successfully loaded activities from the file
        } catch (FileNotFoundException e) {
            System.out.println("File not found. Starting with an empty planner.");

        } catch (Exception e) {

            loadFailed = true;

            // Remove partially loaded activities and their keyword index
            allActivities.clear();
            titleIndex.clear();

            JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage(), "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Parses a time string in the format "YYYY/MM/DD,HH:MM" and returns a Time
     * object.
     * 
     * @param time The time string to parse
     * @return A Time object representing the parsed time, or null if parsing fails
     */

    public Time parseTime(String time) {

        if (time == null || !time.matches("\\d+/\\d+/\\d+,\\s*\\d+:\\d+")) {
            return null;
        }

        // Try to parse the time string and create a Time object
        try {
            String[] split = time.split("/");

            int year = Integer.parseInt(split[0]);
            int month = Integer.parseInt(split[1]);

            split = split[2].split(",");
            int date = Integer.parseInt(split[0]);

            split = split[1].split(":");

            int hour = Integer.parseInt(split[0].trim());
            int min = Integer.parseInt(split[1].trim());

            return new Time(year, month, date, hour, min);

        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            return null;
        }
    }

    /**
     * Extracts the value from a line in the format "key = value".
     * 
     * @param line        The line to extract the value from
     * @param expectedKey The expected key to match (case-insensitive)
     * @return The extracted value
     */
    public String getFileValue(String line, String expectedKey) {

        String[] parts = line.split("=", 2);

        // Check if the line has the expected key and a value
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid file format");
        }

        String key = parts[0].trim();

        // Check if the key matches the expected key 
        if (!key.equalsIgnoreCase(expectedKey)) {
            throw new IllegalArgumentException(
                    "Expected " + expectedKey + " but found " + key);
        }

        String value = parts[1].trim();

        // Remove surrounding quotes if present, and validate the format
        if (value.startsWith("\"") && value.endsWith("\"") && value.length() >= 2) {
            value = value.substring(1, value.length() - 1);
        } else if (value.startsWith("\"") || value.endsWith("\"")) {
            throw new IllegalArgumentException("Invalid quotation marks in file.");
        }

        return value;
    }

    /**
     * Saves the activities to a file.
     * 
     * @param fileName The name of the file to save activities to
     * @return true if the activities were saved successfully, false otherwise
     */

    public boolean saveFile(String fileName) {

        // If loading from a file failed, do not save to avoid overwriting data
        if (loadFailed) {
            JOptionPane.showMessageDialog(
                    null,
                    "Saving cancelled because the activity file failed to load.",
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // If no filename is provided, use the default filename
        if (fileName == null || fileName.isBlank()) {
            fileName = "activities.txt";
            System.out.println("No filename specified. FileName: activities.txt");
        }

        // Try to write the activities to the specified file
        try (PrintWriter output = new PrintWriter(new FileWriter(fileName))) {

            for (int i = 0; i < allActivities.size(); i++) {

                Activity activity = allActivities.get(i);

                if (activity instanceof HomeActivity) {
                    output.println("type = \"home\"");
                } else if (activity instanceof SchoolActivity) {
                    output.println("type = \"school\"");
                } else if (activity instanceof OtherActivity) {
                    output.println("type = \"other\"");
                }

                output.println("title =\"" + activity.getTitle() + "\"");
                output.println("start =\"" + activity.getStartTime() + "\"");
                output.println("end =\"" + activity.getEndTime() + "\"");
                output.println("comment =\"" + activity.getComment() + "\"");

                if (activity instanceof OtherActivity) {
                    OtherActivity other = (OtherActivity) activity;
                    output.println("location =\"" + other.getLocation() + "\"");
                }
            }

            output.flush();

            // Check for errors during writing
            if (output.checkError()) {
                throw new IOException("Failed to write all activity data.");
            }

            System.out.println("Activities saved successfully.");

            return true;

        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Error saving file: " + e.getMessage(),
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);

            return false;
        }
    }

    /**
     * Adds an activity using values entered in the GUI.
     *
     * @param type     The type of activity
     * @param title    The activity title
     * @param start    The starting time
     * @param end      The ending time
     * @param comment  The activity comment
     * @param location The location for other activities
     * @return The activity that was added
     * @throws IllegalArgumentException if input is invalid
     */
    public Activity addActivityFromGUI(String type, String title, Time start, Time end, String comment,
            String location) {

            // Validate input fields for line breaks and emptiness
        if ((title != null && title.matches("(?s).*\\R.*"))
                || (comment != null && comment.matches("(?s).*\\R.*"))
                || (location != null && location.matches("(?s).*\\R.*"))) {

            throw new IllegalArgumentException(
                    "Fields cannot contain line breaks.");
        }

        // Validate title and time inputs
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (start == null || end == null || start.compareTo(end) >= 0) {
            throw new IllegalArgumentException(
                    "Starting time must be before ending time.");
        }

        // Create the appropriate activity object based on the type
        Activity activity;

        if ("home".equals(type)) {

            activity = new HomeActivity(
                    title.trim(), start, end, comment);

        } else if ("school".equals(type)) {

            activity = new SchoolActivity(
                    title.trim(), start, end, comment);

        } else if ("other".equals(type)) {

            if (location == null || location.trim().isEmpty()) {
                throw new IllegalArgumentException(
                        "Location cannot be empty for other activities.");
            }

            activity = new OtherActivity(
                    title.trim(), start, end, comment, location.trim());

        } else {
            throw new IllegalArgumentException("Invalid activity type.");
        }

        // Add the activity to the list and index
        allActivities.add(activity);
        addToIndex(activity, allActivities.size() - 1);

        return activity;
    }

    /**
     * Searches for activities based on the specified criteria.
     *
     * @param type     The type of activity to search for (can be null or empty)
     * @param keywords The keywords to search in the title (can be null or empty)
     * @param start    The start time of the search range (can be null)
     * @param end      The end time of the search range (can be null)
     * @return A string representation of the matching activities
     */
    public String searchActivitiesFromGUI(String type, String keywords, Time start, Time end) {

        // Validate that the search start time is before the search end time
        if (start != null && end != null && start.compareTo(end) >= 0) {
            throw new IllegalArgumentException(
                    "Search start must be before search end.");
        }

        ArrayList<Integer> positions = new ArrayList<>();

        // If no keywords are provided, add all activity positions to the list
        if (keywords == null || keywords.trim().isEmpty()) {

            for (int i = 0; i < allActivities.size(); i++) {
                positions.add(i);
            }

        } else {

            String normalized = keywords.toLowerCase()
                    .replaceAll("^[^a-z0-9]+|[^a-z0-9]+$", "");

            if (normalized.isEmpty()) {
                throw new IllegalArgumentException(
                        "Invalid title keywords.");
            }

            String[] words = normalized.split("[^a-z0-9]+");

            if (titleIndex.containsKey(words[0])) {
                positions.addAll(titleIndex.get(words[0]));
            }

            // For each additional keyword, retain only the positions that match all keywords
            for (int i = 1; i < words.length; i++) {

                if (titleIndex.containsKey(words[i])) {

                    positions.retainAll(titleIndex.get(words[i]));

                } else {

                    positions.clear();
                    break;
                }
            }
        }

        StringBuilder results = new StringBuilder();

        // Iterate through the positions and check for type and time matches
        for (int index : positions) {

            Activity activity = allActivities.get(index);

            boolean typeMatch = type == null || type.isEmpty()
                    || (type.equals("home") && activity instanceof HomeActivity)
                    || (type.equals("school") && activity instanceof SchoolActivity)
                    || (type.equals("other") && activity instanceof OtherActivity);

            if (typeMatch && timeMatch(
                    activity.getStartTime(),
                    activity.getEndTime(),
                    start,
                    end)) {

                if (results.length() > 0) {
                    results.append("\n\n");
                }

                results.append(activity.toString());
            }
        }

        // Return the search results or a message if no activities were found
        return results.length() == 0
                ? "No activities found."
                : results.toString();
    }

}
