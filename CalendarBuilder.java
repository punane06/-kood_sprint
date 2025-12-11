package sprint;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;

public class CalendarBuilder {
    /**
     * Helper method to format the day number according to the requirements:
     * 1-digit days get two leading spaces ("  1").
     * 2-digit days get one leading space (" 10").
     * @param day The day number (1-31).
     * @return The formatted string.
     */
    private static String formatDay(int day) {
        if (day < 10) {
            // single-digit days get two leading spaces
            return "  " + day; 
        } else {
            // double-digit days get one leading space
            return " " + day; 
        }
    }

    /**
     * Generates a visual representation of the calendar for the given month and year.
     * @param monthName The name of the month (e.g., "May").
     * @param year The year (e.g., 1993).
     * @return The formatted calendar string.
     */
    public static String buildCalendar(String monthName, int year) {
        
        // 1. Convert month name to Month enum and find the first day of the month.
        Month month;
        try {
            // Parse month name (e.g., "May") using US locale for consistency.
            month = Month.valueOf(monthName.toUpperCase(Locale.US)); 
        } catch (IllegalArgumentException e) {
            return "Invalid Month Name"; 
        }
        
        // LocalDate object for the first day of the specified month and year.
        LocalDate firstOfMonth = LocalDate.of(year, month, 1);
        int daysInMonth = firstOfMonth.lengthOfMonth();
        
        StringBuilder calendar = new StringBuilder();

        // 2. Build the Header: "MONTH YEAR"
        String monthHeader = firstOfMonth.getMonth().getDisplayName(TextStyle.FULL, Locale.US).toUpperCase(Locale.US);
        calendar.append(monthHeader).append(" ").append(year).append("\n");
        
        // 3. Build the Weekday Header: "Mon Tue Wed Thu Fri Sat Sun"
        calendar.append("Mon Tue Wed Thu Fri Sat Sun\n");
        
        // 4. Calculate the offset for the first week.
        // DayOfWeek.getValue() returns 1 for Monday, 7 for Sunday.
        // Offset is (DayOfWeek - 1) * 4 spaces/slot.
        int offset = firstOfMonth.getDayOfWeek().getValue() - 1; 

        // 5. Append initial empty spaces for the first week.
        // empty day gets 4 spaces ("    ")
        for (int i = 0; i < offset; i++) {
            calendar.append("    "); 
        }

        // Current date object to iterate through.
        LocalDate currentDate = firstOfMonth;
        
        // 6. Iterate through all days in the month.
        for (int day = 1; day <= daysInMonth; day++) {
            
            DayOfWeek dayOfWeek = currentDate.getDayOfWeek();

            // Append the formatted day number ("  1" or " 10").
            calendar.append(formatDay(day));
            
            // Determine if a newline or a single space should follow.
            boolean isSunday = (dayOfWeek == DayOfWeek.SUNDAY);
            boolean isLastDayOfMonth = (day == daysInMonth);
            
            if (isSunday || isLastDayOfMonth) {
                // End of the week OR end of the month: add a newline.
                calendar.append("\n");
            } else {
                // All other days: add the required single space after the day number.
                calendar.append(" ");
            }
            
            // Move to the next date for the next iteration.
            currentDate = currentDate.plusDays(1);
        }
        
        // 7. Return the final string, trimmed for any trailing whitespace.
        // The last newline is preserved, but any space after that or before the start is removed.
        return calendar.toString().trim();
    }
}
