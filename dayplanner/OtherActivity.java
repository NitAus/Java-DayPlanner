package dayplanner;

/**
 * Represents an activity outside home and school.
 */
public class OtherActivity extends Activity {

    private String location;

    /**
     * Creates a new other activity.
     * 
     * @param title     The title of the activity
     * @param startTime The start time of the activity
     * @param endTime   The end time of the activity
     * @param comment   The comment for the activity
     * @param location  The location of the activity
     */

    public OtherActivity(String title, Time startTime, Time endTime, String comment, String location) {

        super(title, startTime, endTime, comment);

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException(
                    "Location cannot be empty.");
        }

        this.location = location;
    }

    /**
     * Returns the location of the other activity.
     * 
     * @return The location of the activity
     */
    public String getLocation() {


        return location;
    }

    /**
     * Sets the location of the other activity.
     * 
     * @param location The new location of the activity
     */

    public void setLocation(String location) {

        if (location == null || location.isBlank()) {
            throw new IllegalArgumentException(
                    "Location cannot be empty.");
        }

        this.location = location;
    }

    /**
     * Returns a string representation of the other activity.
     * 
     * @return A string representation of the activity
     */
    @Override
    public String toString() {
        return "Title: " + getTitle() + "\nStart Time: " + getStartTime() + "\nEnd Time: " + getEndTime()
                + "\nComment: " + getComment()
                + "\nLocation: " + location;
    }

    /**
     * Checks if this other activity is equal to another object.
     * 
     * @param obj The object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof OtherActivity)) {
            return false;
        }

        // Cast the object to OtherActivity
        OtherActivity other = (OtherActivity) obj;

        return getTitle().equals(other.getTitle()) && getStartTime().equals(other.getStartTime())
                && getEndTime().equals(other.getEndTime())
                && java.util.Objects.equals(getComment(), other.getComment())
                && java.util.Objects.equals(location, other.location);
    }

    /**
     * Returns the hash code for this other activity.
     *
     * @return The hash code
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), location);
    }

    /**
     * Creates a copy of another other activity.
     *
     * @param other The other activity to copy
     */
    public OtherActivity(OtherActivity other) {

        super(other);
        this.location = other.location;
    }

}
