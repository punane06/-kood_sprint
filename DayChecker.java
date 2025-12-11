package sprint;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class DayChecker {
    public static String checkDayType(LocalDate date) {

        // 1. Extract the day of the week, which is an enum (MONDAY, TUESDAY, etc.).
        DayOfWeek day = date.getDayOfWeek();
        
        // 2. Use a traditional switch statement on the DayOfWeek enum.
        switch (day) {
            
            // Case 1: Wednesday (Hump Day!)
            case WEDNESDAY:
                return "Hump Day!";

            // Case 2: Weekend (Saturday or Sunday)
            case SATURDAY:
            case SUNDAY:
                return "Weekend";

            // Case 3: Default (All other days are Weekdays)
            default:
                return "Weekday";
        }
    }
}
