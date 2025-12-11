package sprint;

public class AreaCalculator {
    private static double roundToTwoDecimalPlaces(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
    
    public static double calculateArea(double side) {
        double area = side * side;
        return roundToTwoDecimalPlaces(area);
    }

    public static double calculateArea(double length, double width) {
        double area = length * width;
        return roundToTwoDecimalPlaces(area);
    }
    
    public static double calculateArea(double radius, boolean calculate) {
        
        if (!calculate) {
            return Double.NaN;
        }
        
        double area = Math.PI * radius * radius;
        
        return roundToTwoDecimalPlaces(area);
    }
}
