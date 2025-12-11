package sprint;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class WeekendCalculator {
    public long countWeekendDays(LocalDate startDate, LocalDate endDate) {
        
        // Check if the range is valid. If start is after end, return 0.
        if (startDate.isAfter(endDate)) {
            return 0; 
        }

        // 1. Calculate the total number of days in the range (inclusive).
        // ChronoUnit.DAYS.between gives the count of days *between* the two, 
        // so we add 1 to include the endDate itself.
        long totalDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        
        long weekendDays = 0;
        
        // 2. Iterate through each day in the range.
        for (long i = 0; i < totalDays; i++) {
            
            // Get the current date by adding the offset 'i' to the start date.
            LocalDate currentDate = startDate.plusDays(i);
            
            // Get the DayOfWeek enum for the current date.
            DayOfWeek day = currentDate.getDayOfWeek();
            
            // 3. Check if the day is a weekend day.
            if (day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY) {
                weekendDays++;
            }
        }
        
        // 4. Return the final count.
        return weekendDays;
    }
}
