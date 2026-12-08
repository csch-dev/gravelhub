package de.zupero.gravelhub;

import org.json.JSONException;
import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

import java.util.List;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class TourParserTest {

    @Test
    public void addition_isCorrect() {
        String json = "[{"
                + "\"name\":\"Dresdner Heide GPX Tour\","
                + "\"description\":\"Imported from GPX\","
                + "\"distance\":0.23721984757176906,"
                + "\"elevationGain\":15,"
                + "\"duration\":1"
                + "}]";
        try {
            List<Tour> tours = TourParser.parseTours(json);
            Assert.assertEquals(1, tours.size());
            assertEquals(0.23721984757176906, tours.get(0).getDistance(), 0.000001);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
    }