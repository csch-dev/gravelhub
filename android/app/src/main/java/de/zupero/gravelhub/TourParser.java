package de.zupero.gravelhub;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class TourParser {

    private TourParser(){}

    public static List<Tour> parseTours(String json) throws org.json.JSONException {
        JSONArray items = new JSONArray(json);
        List<Tour> tours = new ArrayList<>();
        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.getJSONObject(i);
            String name = item.getString("name");
            String description = item.getString("description");
            double distance = item.getDouble("distance");
            int elevationGain = item.getInt("elevationGain");
            int duration = item.getInt("duration");
            Tour tour = new Tour(name, description, distance, elevationGain, duration );
            tours.add(tour);
        }

        return tours;
    }

}
