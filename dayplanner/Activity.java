package dayplanner;

/**
 * Represents a generic activity with a title, start time, end time, and
 * comment.
 */
public abstract class Activity {

    private String title;

    private Time startTime;

    private Time endTime;

    private String comment;

    /**
     * Creates a new activity with the specified title, start time, end time, and
     * comment.
     * 
     * @param title     The title of the activity
     * @param startTime The start time of the activity
     * @param endTime   The end time of the activity
     * @param comment   The comment for the activity
     */

    Activity(String title, Time startTime, Time endTime, String comment) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException("Times cannot be null.");
        }

        if (startTime.compareTo(endTime) >= 0) {
            throw new IllegalArgumentException(
                    "Starting time must be before ending time.");
        }

        this.title = title;
        this.startTime = new Time(startTime);
        this.endTime = new Time(endTime);
        this.comment = comment;
    }

    /**
     * Returns the title of the activity
     * 
     * @return The title of the activity
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the start time of the activity.
     * 
     * @return The start time of the activity
     */

    public Time getStartTime() {
        return new Time(startTime);
    }

    /**
     * Returns the end time of the activity.
     * 
     * @return The end time of the activity
     */
    public Time getEndTime() {
        return new Time(endTime);
    }

    /**
     * Returns the comment for the activity.
     * 
     * @return The comment for the activity
     */
    public String getComment() {
        return comment;
    }

    // Setters

    /**
     * Sets the title of the activity.
     * 
     * @param title The new title of the activity
     */
    public void setTitle(String title) {

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        this.title = title;
    }

    /**
     * Sets the start time of the activity.
     * 
     * @param startTime The new start time of the activity
     */
    public void setStartTime(Time startTime) {

        if (startTime == null) {
            throw new IllegalArgumentException("Start time cannot be null.");
        }

        if (startTime.compareTo(endTime) >= 0) {
            throw new IllegalArgumentException(
                    "Starting time must be before ending time.");
        }
        this.startTime = new Time(startTime);
    }

    /**
     * Sets the end time of the activity.
     * 
     * @param endTime The new end time of the activity
     */
    public void setEndTime(Time endTime) {

        if (endTime == null) {
            throw new IllegalArgumentException("End time cannot be null.");
        }

        if (startTime.compareTo(endTime) >= 0) {
            throw new IllegalArgumentException(
                    "Ending time must be after starting time.");
        }

        this.endTime = new Time(endTime);
    }

    /**
     * Sets the comment for the activity.
     * 
     * @param comment The new comment for the activity
     */
    public void setComment(String comment) {
        this.comment = comment;
    }

    /**
     * Returns a string representation of the activity.
     * 
     * @return A string representation of the activity
     */
    @Override
    public String toString() {
        return "Title: " + title + "\nStart Time: " + startTime + "\nEnd Time: " + endTime + "\nComment: " + comment;
    }

    /**
     * Checks if this activity is equal to another object.
     * 
     * @param obj The object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Activity other = (Activity) obj;

        return title.equals(other.title)
                && startTime.equals(other.startTime)
                && endTime.equals(other.endTime)
                && java.util.Objects.equals(comment, other.comment);
    }

    /**
     * Returns a hash code for this activity.
     *
     * @return The hash code
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(getClass(), title, startTime, endTime, comment);
    }

    /**
     * Creates a copy of another activity.
     *
     * @param other The activity to copy
     */
    protected Activity(Activity other) {

        this(
                other.getTitle(),
                other.getStartTime(),
                other.getEndTime(),
                other.getComment());
    }

}
