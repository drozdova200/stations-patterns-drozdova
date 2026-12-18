package by.bch.stations;

import java.util.List;

public class JsonFormat implements ReportFormat {
    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder();
        result.append("[");
        for (int i = 0; i < stations.size(); i++) {
            Station station = stations.get(i);
            if (i > 0) result.append(",");
            result.append("{\"name\":\"").append(station.getName())
                    .append("\",\"type\":\"").append(station.getType())
                    .append("\",\"tracks\":").append(station.getTracks()).append("}");
        }
        result.append("]");
        return result.toString();
    }
}