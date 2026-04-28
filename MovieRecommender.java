import java.util.*;
import java.io.*;

public class MovieRecommender {
    
    // Movie data structure
    static class Movie {
        String id;
        String title;
        String genre;
        int releaseYear;
        double rating;
        
        Movie(String id, String title, String genre, int releaseYear, double rating) {
            this.id = id;
            this.title = title;
            this.genre = genre;
            this.releaseYear = releaseYear;
            this.rating = rating;
        }
        
        @Override
        public String toString() {
            return String.format("[%s] %s | %s | %d | Rating: %.1f/5", 
                id, title, genre, releaseYear, rating);
        }
    }
    
    // User preference structure
    static class UserPreference {
        String preferredGenre;
        int minRating;
        int preferredDecade;
        
        UserPreference(String genre, int minRating, int decade) {
            this.preferredGenre = genre;
            this.minRating = minRating;
            this.preferredDecade = decade;
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Sample movie database
        List<Movie> movieDatabase = createMovieDatabase();
        
        System.out.println("===========================================");
        System.out.println("    MOVIE RECOMMENDATION SYSTEM");
        System.out.println("===========================================\n");
        
        // Get user preferences
        UserPreference userPref = getUserPreferences(scanner);
        
        // Find recommendations
        List<Movie> recommendations = findRecommendations(movieDatabase, userPref);
        
        // Display results
        displayRecommendations(recommendations);
        
        scanner.close();
    }
    
    static List<Movie> createMovieDatabase() {
        List<Movie> movies = new ArrayList<>();
        
        movies.add(new Movie("M001", "The Matrix", "Action", 1999, 4.5));
        movies.add(new Movie("M002", "Inception", "Sci-Fi", 2010, 4.7));
        movies.add(new Movie("M003", "The Dark Knight", "Action", 2008, 4.8));
        movies.add(new Movie("M004", "Pulp Fiction", "Drama", 1994, 4.6));
        movies.add(new Movie("M005", "Forrest Gump", "Drama", 1994, 4.7));
        movies.add(new Movie("M006", "The Shawshank Redemption", "Drama", 1994, 4.8));
        movies.add(new Movie("M007", "Fight Club", "Drama", 1999, 4.5));
        movies.add(new Movie("M008", "Interstellar", "Sci-Fi", 2014, 4.6));
        movies.add(new Movie("M009", "The Godfather", "Crime", 1972, 4.8));
        movies.add(new Movie("M010", "Goodfellas", "Crime", 1990, 4.6));
        movies.add(new Movie("M011", "The Silence of the Lambs", "Thriller", 1991, 4.5));
        movies.add(new Movie("M012", "Se7en", "Thriller", 1995, 4.4));
        movies.add(new Movie("M013", "Toy Story", "Animation", 1995, 4.3));
        movies.add(new Movie("M014", "Finding Nemo", "Animation", 2003, 4.4));
        movies.add(new Movie("M015", "The Avengers", "Action", 2012, 4.2));
        
        return movies;
    }
    
    static UserPreference getUserPreferences(Scanner scanner) {
        System.out.println("Let's find your perfect movie!\n");
        
        System.out.print("Enter your favorite genre (Action/Drama/Sci-Fi/Thriller/Crime/Animation): ");
        String genre = scanner.nextLine().trim();
        if (genre.isEmpty()) genre = "Action";
        
        System.out.print("Minimum rating (1-5): ");
        int minRating = 3;
        try {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                minRating = Integer.parseInt(input);
            }
        } catch (NumberFormatException e) {
            System.out.println("Using default rating: 3");
        }
        
        System.out.print("Preferred decade (e.g., 1990, 2000, 2010): ");
        int decade = 1990;
        try {
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                decade = Integer.parseInt(input);
            }
        } catch (NumberFormatException e) {
            System.out.println("Using default decade: 1990s");
        }
        
        System.out.println("\nPreferences saved!");
        return new UserPreference(genre, minRating, decade);
    }
    
    static List<Movie> findRecommendations(List<Movie> movies, UserPreference pref) {
        List<Movie> matches = new ArrayList<>();
        
        for (Movie movie : movies) {
            int score = calculateMatchScore(movie, pref);
            
            if (score >= 2) {  // At least 2 matching criteria
                matches.add(movie);
            }
        }
        
        // Sort by rating descending
        matches.sort((a, b) -> Double.compare(b.rating, a.rating));
        
        return matches;
    }
    
    static int calculateMatchScore(Movie movie, UserPreference pref) {
        int score = 0;
        
        // Genre match
        if (movie.genre.equalsIgnoreCase(pref.preferredGenre)) {
            score += 3;
        }
        
        // Rating match
        if (movie.rating >= pref.minRating) {
            score += 2;
        }
        
        // Decade match
        int movieDecade = (movie.releaseYear / 10) * 10;
        if (movieDecade == pref.preferredDecade) {
            score += 1;
        }
        
        return score;
    }
    
    static void displayRecommendations(List<Movie> recommendations) {
        System.out.println("\n===========================================");
        System.out.println("    YOUR PERSONALIZED RECOMMENDATIONS");
        System.out.println("===========================================\n");
        
        if (recommendations.isEmpty()) {
            System.out.println("No movies match your preferences.");
            System.out.println("Try adjusting your criteria!");
            return;
        }
        
        System.out.println("Found " + recommendations.size() + " movies for you:\n");
        
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println((i + 1) + ". " + recommendations.get(i));
        }
        
        System.out.println("\n===========================================");
    }
}