

import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static org.testng.Assert.assertThrows;
import static org.testng.AssertJUnit.assertEquals;
import static org.testng.AssertJUnit.assertTrue;

public class unitest {

// ==========================
    // Cosine Similarity Tests
    // ==========================

    @Test
    void testIdenticalVectors() {

        double[] v1 = {1,2,3};
        double[] v2 = {1,2,3};
        double[] w  = {1,1,1};

        assertEquals(1.0,
                RecommendationEngine.calculateSimilarity(v1,v2,w),
                0.0001);
    }

    @Test
    void testOrthogonalVectors() {

        double[] v1 = {1,0};
        double[] v2 = {0,1};
        double[] w  = {1,1};

        assertEquals(0.0,
                RecommendationEngine.calculateSimilarity(v1,v2,w),
                0.0001);
    }

    @Test
    void testWeightedSimilarity() {

        double[] v1 = {1.0, 1.0};
        double[] v2 = {1.0, 0.0};
        double[] w  = {0.5, 0.5};

        double sim = RecommendationEngine.calculateSimilarity(v1,v2,w);

        assertEquals(0.7071, sim, 0.01);
    }

    @Test
    void testLengthMismatch() {

        double[] v1 = {1,2,3};
        double[] v2 = {1,2};
        double[] w  = {1,1,1};

        assertThrows(IllegalArgumentException.class, () ->
                RecommendationEngine.calculateSimilarity(v1,v2,w));
    }

    @Test
    void testEmptyVector() {

        double[] v1 = {};
        double[] v2 = {};
        double[] w  = {};

        assertThrows(IllegalArgumentException.class, () ->
                RecommendationEngine.calculateSimilarity(v1,v2,w));
    }

    @Test
    void testNullInput() {

        assertThrows(IllegalArgumentException.class, () ->
                RecommendationEngine.calculateSimilarity(null,null,null));
    }

    @Test
    void testZeroVector() {

        double[] v1 = {0,0,0};
        double[] v2 = {1,2,3};
        double[] w  = {1,1,1};

        assertEquals(0.0,
                RecommendationEngine.calculateSimilarity(v1,v2,w),
                0.0001);
    }

    @Test
    void testExtremeWeightEffect() {

        double[] v1 = {1,0};
        double[] v2 = {1,1};
        double[] w  = {1000,1};

        double sim = RecommendationEngine.calculateSimilarity(v1,v2,w);

        assertTrue(sim > 0.9); // המשקל הראשון שולט
    }

    // ==========================
    // Recommendation Tests
    // ==========================

    @Test
    void testTopKWorks() {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("A", new double[]{1,0}));
        movies.add(new Movie("B", new double[]{0.9,0}));
        movies.add(new Movie("C", new double[]{0,1}));
        movies.add(new Movie("D", new double[]{0.8,0}));

        double[] target = {1,0};
        double[] weights = {1,1};

        List<Movie> recs = RecommendationEngine.getRecommendations(
                movies, target, weights, 2);

        assertEquals(2, recs.size());
    }

    @Test
    void testRecommendationsAreSorted() {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Perfect", new double[]{1,0}));
        movies.add(new Movie("Medium", new double[]{0.5,0}));
        movies.add(new Movie("Bad", new double[]{0,1}));

        double[] target = {1,0};
        double[] weights = {1,1};

        List<Movie> recs = RecommendationEngine.getRecommendations(
                movies, target, weights, 3);

        assertEquals("Perfect", recs.get(0).getName());
        assertEquals("Medium", recs.get(1).getName());
        assertEquals("Bad", recs.get(2).getName());
    }

    @Test
    void testOriginalListNotModified() {

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("A", new double[]{1,0}));
        movies.add(new Movie("B", new double[]{0,1}));

        double[] target = {1,0};
        double[] weights = {1,1};

        RecommendationEngine.getRecommendations(
                movies, target, weights, 2);

        assertEquals(2, movies.size()); // הרשימה לא השתנתה
    }
}
