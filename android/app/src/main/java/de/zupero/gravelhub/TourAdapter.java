package de.zupero.gravelhub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.text.NumberFormat;
import java.util.List;


public class TourAdapter extends ArrayAdapter<Tour> {

    public TourAdapter(Context context, List<Tour> tours) {
        super(context, R.layout.item_tour_details, tours);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View row = convertView;
        if (row == null) {
            row = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_tour_details, parent, false);
        }

        Tour tour = getItem(position);

        TextView tourName = row.findViewById(R.id.tourName);
        TextView tourDescription = row.findViewById(R.id.tourDescription);
        TextView tourDistance = row.findViewById(R.id.tourDistance);
        TextView tourElevationGain = row.findViewById(R.id.tourElevationGain);
        TextView tourDuration = row.findViewById(R.id.tourDuration);

        tourName.setText(tour.getName());
        tourDescription.setText(tour.getDescription());
        NumberFormat distanceFormat = NumberFormat.getNumberInstance();
        distanceFormat.setMaximumFractionDigits(2);

        tourDistance.setText(distanceFormat.format(tour.getDistance()) + " km ");
        tourElevationGain.setText(tour.getElevationGain() + " m ");
        tourDuration.setText(tour.getDuration() + " min ");
        return row;
    }
}