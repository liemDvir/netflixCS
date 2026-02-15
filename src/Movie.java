import java.util.Arrays;

public class Movie {

    private String name;
    private double[] features;

    public Movie() {
    }

    public Movie(String title, double[] features) {
        this.name = title;
        this.features = features;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double[] getFeatures() {
        return features;
    }

    public void setFeatures(double[] features) {
        this.features = features;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "title='" + name + '\'' +
                ", features=" + Arrays.toString(features) +
                '}';
    }
}
