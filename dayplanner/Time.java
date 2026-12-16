package dayplanner;

/**
 * Represents a time with year, month, day, hour, and minute.
 */
public class Time implements Comparable<Time> {

    private int year;
    private int month;
    private int day;
    private int hour;
    private int minute;

    /**
     * Creates a new Time Object with the specified year, month, day hour, and
     * minute.
     * 
     * @param year   The year
     * @param month  The month (1-12)
     * @param day    The Day (1-31)
     * @param hour   The hour (0-23)
     * @param minute The minute (0-59)
     * @throws IllegalArgumentException if the time is invalid
     */
    public Time(int year, int month, int day, int hour, int minute) {
        // Validate the time parameters and initialize the fields
        if (isValidTime(year, month, day, hour, minute)) {
            this.year = year;
            this.month = month;
            this.day = day;
            this.hour = hour;
            this.minute = minute;
        } else {
            throw new IllegalArgumentException("Invalid time");
        }
    }

    /**
     * Checks if the given time parameters represent a valid time.
     * 
     * @param year   The year
     * @param month  The month (1-12)
     * @param day    The day (1-31)
     * @param hour   The hour (0-23)
     * @param minute The minute (0-59)
     * @return true if the time is valid, false otherwise
     */
    public static boolean isValidTime(int year, int month, int day, int hour, int minute) {

        if (year < 1) {

            return false;
        }

        if (month < 1 || month > 12) {

            return false;
        }

        if (hour < 0 || hour > 23) {

            return false;
        }

        if (minute < 0 || minute > 59) {

            return false;
        }

        int daysInMonth = 0;

        // Determine the number of days in the given month
        if (month == 2) {

            if (isLeapYear(year)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }

        } else if (month == 4 || month == 6 || month == 9 || month == 11) {

            daysInMonth = 30;

        } else {

            daysInMonth = 31;
        }

        if (day < 1 || day > daysInMonth) {
            return false;
        }

        return true;
    }

    /**
     * Checks if the given year is a leap year.
     * 
     * @param year The year to check
     * @return true if the year is a leap year, false otherwise
     */
    public static boolean isLeapYear(int year) {

        // A year is a leap year if it is divisible by 4, but not divisible by 100,
        // unless it is also divisible by 400
        return (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
    }

    /**
     * Returns the year.
     * 
     * @return The year
     */
    public int getYear() {
        return year;
    }

    /**
     * Returns the month of the time.
     * 
     * @return The month (1-12)
     */
    public int getMonth() {

        return month;

    }

    /**
     * Returns the day of the time.
     * 
     * @return The day (1-31)
     */
    public int getDay() {
        return day;
    }

    /**
     * Returns the hour of the time.
     * 
     * @return The hour (0-23)
     */
    public int getHour() {
        return hour;
    }

    /**
     * Returns the minute of the time.
     * 
     * @return The minute (0-59)
     */

    public int getMinute() {
        return minute;
    }

    /**
     * Returns a string representation of the time in the format "YYYY/MM/DD,
     * HH:MM".
     * 
     * @return A string representation of the time
     */
    @Override
    public String toString() {
        return year + "/" + month + "/" + day + ", " + String.format("%02d:%02d", hour, minute);
    }

    /**
     * Compares this time with another time.
     * 
     * @param other The other time to compare with
     * @return A negative integer, zero, or a positive integer as this time is less
     *         than, equal to, or greater than the specified time
     */
    @Override
    public int compareTo(Time other) {

        // Compare the year, month, day, hour, and minute in order
        if (year != other.year)
            return Integer.compare(year, other.year);

        if (month != other.month)
            return Integer.compare(month, other.month);

        if (day != other.day)
            return Integer.compare(day, other.day);

        if (hour != other.hour)
            return Integer.compare(hour, other.hour);

        return Integer.compare(minute, other.minute);

    }

    /**
     * Checks if this time is equal to another object.
     * 
     * @param obj The object to compare with
     * @return true if the objects are equal, false otherwise
     */

    @Override
    public boolean equals(Object obj) {

        if (obj == this) {
            return true;
        }

        if (!(obj instanceof Time)) {
            return false;
        }

        Time other = (Time) obj;

        return year == other.year && month == other.month && day == other.day && hour == other.hour
                && minute == other.minute;
    }

    /**
     * Returns a hash code for this time.
     *
     * @return The hash code
     */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(year, month, day, hour, minute);
    }

    /**
     * Sets a new date and time.
     * 
     * @param year   The year
     * @param month  The month
     * @param day    The day
     * @param hour   The hour
     * @param minute The minute
     */
    public void setTime(int year, int month, int day, int hour, int minute) {

        // Validate the time parameters and update the fields
        if (isValidTime(year, month, day, hour, minute)) {
            this.year = year;
            this.month = month;
            this.day = day;
            this.hour = hour;
            this.minute = minute;
        } else {
            throw new IllegalArgumentException("Invalid time");
        }
    }

    /**
     * Creates a copy of another Time object.
     *
     * @param other The Time object to copy
     */
    public Time(Time other) {

        if (other == null) {
            throw new NullPointerException("Time cannot be null.");
        }

        this.year = other.year;
        this.month = other.month;
        this.day = other.day;
        this.hour = other.hour;
        this.minute = other.minute;
    }

}