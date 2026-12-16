package dayplanner;

/**
 * Represents a home activity.
 */
public class HomeActivity extends Activity {

    /**
     * Creates a new home activity.
     * 
     * @param title     The title of the activity
     * @param startTime The start time of the activity
     * @param endTime   The end time of the activity
     * @param comment   The comment for the activity
     */

    public HomeActivity(String title, Time startTime, Time endTime, String comment) {

        super(title, startTime, endTime, comment);

    }

    /**
     * Checks if this home activity is equal to another object.
     * 
     * @param obj The object to compare with
     * @return true if the objects are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {

        if (!(obj instanceof HomeActivity)) {
            return false;
        }

        // Cast the object to HomeActivity
        HomeActivity other = (HomeActivity) obj;

        return getTitle().equals(other.getTitle()) && getStartTime().equals(other.getStartTime())
                && getEndTime().equals(other.getEndTime())
                && java.util.Objects.equals(getComment(), other.getComment());
    }

    /**
     * Creates a copy of a home activity.
     *
     * @param other The home activity to copy
     */
    public HomeActivity(HomeActivity other) {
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
 * Returns a string representation of the home activity.
 * @return the home activity details
 */
@Override
public String toString() {
    return super.toString();
}

}
