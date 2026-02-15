import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final String filePath =  "C:\\Users\\Asus\\OneDrive\\מסמכים\\מסמכים\\בית ברל\\java\\movies.csv";

    public static void main(String[] args) throws IOException {

        try {

            CsvLoader loader = new CsvLoader();
            loader.load(filePath);


            List<Movie> movies = loader.getMovies();
            List<String> features = loader.getFeatureNames();
            double[] weights = loader.getWeights();

            Scanner scanner = new Scanner(System.in);

            while(true)
            {

                System.out.println("\n===== Movie Recommendation System =====");
                System.out.println("1 - Get recommendation based on an existing movie");
                System.out.println("2 - Get recommendation based on your personal preferences");
                System.out.println("3 - Exit");
                System.out.print("Choose an option: ");

                int choice = scanner.nextInt();

                if (choice == 3) {
                    System.out.println("goodbye!");
                    break;
                }


                if (choice == 1) {

                    printAllMovies(movies);

                    System.out.print("choose by index: ");
                    int index = scanner.nextInt();

                    Movie selected = movies.get(index);
                    List<Movie> recs = RecommendationEngine.getRecommendations(
                            movies,
                            selected.getFeatures(),
                            weights,
                            4
                    );

                    System.out.println("\nMovies most similar to " + selected.getName() + ":");
                    recs.stream()
                            .filter(m -> !m.getName().equals(selected.getName()))
                            .limit(4)
                            .forEach(m -> System.out.println(m.getName()));
                }


                else if (choice == 2) {

                    double[] userVector = new double[features.size()];

                    for (int i = 0; i < features.size(); i++) {

                        System.out.print("Rate the level of " + features.get(i) + " (0-5): ");
                        userVector[i] = scanner.nextDouble();
                    }

                    List<Movie> recs = RecommendationEngine.getRecommendations(
                            movies,
                            userVector,
                            weights,
                            3
                    );

                    System.out.println("Recommended movies for you:");
                    recs.forEach(m -> System.out.println(m.getName()));
                }

                else {
                    System.out.println("Invalid choice!");
                }


            }

        } catch (IOException e) {
            e.printStackTrace();;
        }
    }
    private static void printAllMovies(List<Movie> movies) {

        System.out.println("\nmovies list: ");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println(i + ". " + movies.get(i).getName());
        }
    }

}