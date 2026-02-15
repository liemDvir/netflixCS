import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvLoader {

    private List<String> featureNames;
    private double[] weights;
    private List<Movie> movies;

    public void load(String path) throws IOException {

        movies = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {

            String headerLine = br.readLine();
            headerLine = headerLine.replace("\uFEFF", ""); // הסרת BOM

            String[] headers = headerLine.split(",");
            featureNames = new ArrayList<>();

            for (int i = 1; i < headers.length; i++) {
                featureNames.add(headers[i]);
            }

            String weightsLine = br.readLine();
            String[] weightTokens = weightsLine.split(",");

            weights = new double[weightTokens.length - 1];
            for (int i = 1; i < weightTokens.length; i++) {
                weights[i - 1] = Double.parseDouble(weightTokens[i]);
            }

            String line;
            while ((line = br.readLine()) != null) {

                String[] tokens = line.split(",");

                String name = tokens[0];
                double[] features = new double[tokens.length - 1];

                for (int i = 1; i < tokens.length; i++) {
                    features[i - 1] = Double.parseDouble(tokens[i]);
                }

                movies.add(new Movie(name, features));
            }
        }
    }

    public List<Movie> getMovies() {
        return movies;
    }

    public List<String> getFeatureNames() {
        return featureNames;
    }

    public double[] getWeights() {
        return weights;
    }
}

