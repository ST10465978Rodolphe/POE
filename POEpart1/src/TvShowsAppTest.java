import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TvShowsAppTest {


    @BeforeEach
    public void setup() {
        TvShowsApp.seriesList.clear();
        TvShowsApp.seriesList.add(new TvShowsAppModel("101", "Extreme Sports", "12", "10"));
        TvShowsApp.seriesList.add(new TvShowsAppModel("102", "Bargain Hunters", "10", "10"));
    }


    @Test
    public void testSearchSeries() {
        boolean found = false;
        for (TvShowsAppModel s : TvShowsApp.seriesList) {
            if (s.getIdentifier().equals("101")) {
                found = true;
                assertEquals("Extreme Sports", s.getName());
                assertEquals("12", s.getAgeLimit());
                assertEquals("10", s.getNumberOfEpisodes());
            }
        }
        assertTrue(found);
    }


    @Test
    public void testSearchSeriesNotFound() {
        boolean found = false;
        for (TvShowsAppModel s : TvShowsApp.seriesList) {
            if (s.getIdentifier().equals("999")) {
                found = true;
            }
        }
        assertFalse(found);
    }


    @Test
    public void testUpdateSeries() {
        for (TvShowsAppModel s : TvShowsApp.seriesList) {
            if (s.getIdentifier().equals("102")) {
                s.setName("Bargain Hunters 2025");
                s.setAgeLimit("11");
                s.setNumberOfEpisodes("12");

                assertEquals("Bargain Hunters 2025", s.getName());
                assertEquals("11", s.getAgeLimit());
                assertEquals("12", s.getNumberOfEpisodes());
            }
        }
    }


    @Test
    public void testDeleteSeries() {
        boolean deleted = false;
        for (int i = 0; i < TvShowsApp.seriesList.size(); i++) {
            if (TvShowsApp.seriesList.get(i).getIdentifier().equals("101")) {
                TvShowsApp.seriesList.remove(i);
                deleted = true;
                break;
            }
        }
        assertTrue(deleted);
    }


    @Test
    public void testDeleteSeriesNotFound() {
        boolean deleted = false;
        for (int i = 0; i < TvShowsApp.seriesList.size(); i++) {
            if (TvShowsApp.seriesList.get(i).getIdentifier().equals("999")) {
                TvShowsApp.seriesList.remove(i);
                deleted = true;
                break;
            }
        }
        assertFalse(deleted);
    }


    @Test
    public void testAgeValid() {
        assertTrue(TvShowsApp.isValidAge("2"));
        assertTrue(TvShowsApp.isValidAge("10"));
        assertTrue(TvShowsApp.isValidAge("18"));
    }


    @Test
    public void testAgeInvalid() {
        assertFalse(TvShowsApp.isValidAge("1"));
        assertFalse(TvShowsApp.isValidAge("19"));
        assertFalse(TvShowsApp.isValidAge("Ten"));
    }
}
