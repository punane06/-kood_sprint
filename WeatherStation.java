package sprint;

import java.util.LinkedHashMap;
import java.util.Map;

public class WeatherStation {
    //Maps to define valid sensor IDs and their corresponding keys
    private final Map<Integer, String> idToKey = new LinkedHashMap<>();
    //Maps to store the current known state of each sensor (null == NULL)
    private final Map<String, Float> state = new LinkedHashMap<>();

    public WeatherStation() {
        //Step 1: Define allowed data points in specific order
        idToKey.put(1, "airTemp");
        idToKey.put(2, "airPressure");
        idToKey.put(7, "precipitation");
        idToKey.put(11, "windSpeed");
        idToKey.put(12, "windDirection");
        idToKey.put(13, "humidity");
        idToKey.put(14, "dewPoint");
        idToKey.put(15, "soilMoisture");
        idToKey.put(22, "cloudCover");

        //Step 2 Initialize all states to NULL
        clearState();
    }

    public void clearState() {
        for (String keyName : idToKey.values()) {
            state.put(keyName, null);
        }
    }

    public void updateState(String message) {
        if (message == null || message.trim().isEmpty()) {
            return;
        }

        //Handle multi-line messages
        String[] rows = message.split("\n");
        for (String row : rows) {
            String[] pair = row.split(",");
            if (pair.length != 2) continue;

            try {
                int id = Integer.parseInt(pair[0].trim());
                String rawValue = pair[1].trim();

                //Requirement: Ignore codes no longer in use
                if (idToKey.containsKey(id)) {
                    String keyName = idToKey.get(id);
                    if (rawValue.equalsIgnoreCase("NULL")) {
                        state.put(keyName, null);
                    } else {
                        //Normalize format to float as per requirements
                        float floatValue = Float.parseFloat(rawValue);
                        state.put(keyName, floatValue);
                    }
                }
            } catch (NumberFormatException e) {
                //Ignore malformed individual data points within a valid CSV
            }
        }
    }

    public String getState() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer, String> entry : idToKey.entrySet()) { 
            String keyName = entry.getValue();
            Float value = state.get(keyName);

            sb.append(keyName).append(":").append(value == null ? "NULL" : String.valueOf(value)).append("\n");
        }
        return sb.toString();
    }
}