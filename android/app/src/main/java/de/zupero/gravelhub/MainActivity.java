package de.zupero.gravelhub;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ListView tourList = findViewById(R.id.tourList);
        Button reloadTours = findViewById(R.id.reloadTours);
        reloadTours.setOnClickListener(view -> {
            refreshTours(tourList, reloadTours);
        });
        refreshTours(tourList, reloadTours);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private List<Tour> loadTours() {
        HttpURLConnection connection = null;

        try {
            URL url = new URL("http://127.0.0.1:8080/api/tours");
            connection = (HttpURLConnection) url.openConnection();
            connection.setConnectTimeout(5_000);
            connection.setReadTimeout(5_000);

            int status = connection.getResponseCode();
            if (status != HttpURLConnection.HTTP_OK) {
                throw new IOException("HTTP " + status);
            }

            StringBuilder json = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    json.append(line);
                }
            }
            return TourParser.parseTours(json.toString());
        } catch (IOException | org.json.JSONException error) {
            throw new CompletionException(error);
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private void refreshTours(ListView tourList, Button reloadTours) {
        reloadTours.setEnabled(false);
        reloadTours.setText(R.string.loading_tours);
        CompletableFuture.supplyAsync(this::loadTours).whenComplete((tours, error) -> runOnUiThread(() -> {
            if (isFinishing() || isDestroyed()) {
                return;
            }
            reloadTours.setEnabled(true);
            reloadTours.setText(R.string.reload_tours);
            if (error != null) {
                Log.e("GravelHub", "Touren konnten nicht geladen werden", error);
                Toast.makeText(this, "Touren konnten nicht geladen werden",
                        Toast.LENGTH_LONG).show();
                return;
            }
            tourList.setAdapter(new TourAdapter(MainActivity.this, tours));
            tourList.setEmptyView(findViewById(R.id.emptyTour));
        }));
    }
}