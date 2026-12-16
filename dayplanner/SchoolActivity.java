package dayplanner;

/**
 * Represents a school activity.
 */
public class SchoolActivity extends Activity {

    /**
     * Creates a new school activity.
     * 
     * @param title     The title of the activity
     * @param startTime The start time of the activity
     * @param endTime   The end time of the activity
     * @param comment   The comment for the activity
     */
    public SchoolActivity(String title, Time startTime, Time endTime, String comment) {
        super(title, startTime, endTime, comment);
    }

    /**
     * Checks if this school activity is equal to another object.
     * 
     * @param obj The object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof SchoolActivity)) {
            return false;
        }

        // Cast the object to SchoolActivity
        SchoolActivity other = (SchoolActivity) obj;

        // Compare the fields of the two SchoolActivity objects
        return getTitle().equals(other.getTitle()) && getStartTime().equals(other.getStartTime())
                && getEndTime().equals(other.getEndTime())
                && java.util.Objects.equals(getComment(), other.getComment());
    }

    /**
     * Creates a copy of a school activity.
     *
     * @param other The school activity to copy
     */
    public SchoolActivity(SchoolActivity other) {
        super(other);
    }


/**
 * Returns the hash code for this activity.
 *
 * @return The hash code
 */
@Override
public int hashCode() {
    return super.hashCode();
}


/**
 * Returns a string representation of the school activity.
 * @return the school activity details
 */
@Override
public String toString() {
    return super.toString();
}

}