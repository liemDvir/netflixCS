import java.util.*;
import java.util.stream.Collectors;

public class RecommendationEngine {

    public static double calculateSimilarity(double[] v1, double[] v2, double[] weights) {

        if (v1 == null || v2 == null || weights == null)
            throw new IllegalArgumentException("array cannot be null");

        if (v1.length == 0 || v1.length != v2.length || v1.length != weights.length)
            throw new IllegalArgumentException("The vector length is wrong");

        double dot = 0;
        double mag1 = 0;
        double mag2 = 0;

        for (int i = 0; i < v1.length; i++) {

            dot += weights[i] * v1[i] * v2[i];
            mag1 += weights[i] * v1[i] * v1[i];
            mag2 += weights[i] * v2[i] * v2[i];
        }

        if (mag1 == 0 || mag2 == 0)
            return 0;

        return dot / (Math.sqrt(mag1) * Math.sqrt(mag2));
    }

    public static List<Movie> getRecommendations(
            List<Movie> movies,
            double[] targetFeatures,
            double[] weights,
            int topK) {

        return movies.stream()
                .sorted((m1, m2) -> Double.compare(
                        calculateSimilarity(m2.getFeatures(), targetFeatures, weights),
                        calculateSimilarity(m1.getFeatures(), targetFeatures, weights)
                ))
                .limit(topK)
                .collect(Collectors.toList());
    }
}
