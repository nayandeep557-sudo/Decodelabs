import java.util.*;

public class MovieClassifier {
    
    static class Point {
        double[] f;
        String label;
        Point(double[] f, String l) { this.f = f; this.label = l; }
    }
    
    static class Dist implements Comparable<Dist> {
        double d; String l;
        Dist(double d, String l) { this.d = d; this.l = l; }
        public int compareTo(Dist o) { return Double.compare(d, o.d); }
    }
    
    static class KNN {
        List<Point> data = new ArrayList<>();
        void add(Point p) { data.add(p); }
        
        String predict(double[] f, int k) {
            List<Dist> dists = new ArrayList<>();
            for (Point p : data) {
                double d = 0;
                for (int i = 0; i < f.length; i++) 
                    d += Math.pow(f[i] - p.f[i], 2);
                dists.add(new Dist(Math.sqrt(d), p.label));
            }
            Collections.sort(dists);
            Map<String, Integer> votes = new HashMap<>();
            for (int i = 0; i < k && i < dists.size(); i++) {
                String l = dists.get(i).l;
                votes.put(l, votes.getOrDefault(l, 0) + 1);
            }
            return Collections.max(votes.entrySet(), Map.Entry.comparingByValue()).getKey();
        }
    }
    
    public static void main(String[] args) {
        KNN knn = new KNN();
        
        // Movie data: [rating, year, popularity] -> genre
        knn.add(new Point(new double[]{4.5, 2020, 85}, "Action"));
        knn.add(new Point(new double[]{4.2, 2019, 90}, "Action"));
        knn.add(new Point(new double[]{4.8, 2021, 95}, "Action"));
        knn.add(new Point(new double[]{4.0, 2018, 75}, "Action"));
        knn.add(new Point(new double[]{4.3, 2022, 88}, "Action"));
        
        knn.add(new Point(new double[]{3.8, 2015, 70}, "Comedy"));
        knn.add(new Point(new double[]{4.0, 2018, 80}, "Comedy"));
        knn.add(new Point(new double[]{3.5, 2010, 65}, "Comedy"));
        knn.add(new Point(new double[]{4.1, 2020, 75}, "Comedy"));
        knn.add(new Point(new double[]{3.9, 2017, 72}, "Comedy"));
        
        knn.add(new Point(new double[]{4.6, 2012, 60}, "Drama"));
        knn.add(new Point(new double[]{4.4, 2008, 55}, "Drama"));
        knn.add(new Point(new double[]{4.7, 2014, 65}, "Drama"));
        knn.add(new Point(new double[]{4.3, 2010, 50}, "Drama"));
        knn.add(new Point(new double[]{4.5, 2016, 58}, "Drama"));
        
        knn.add(new Point(new double[]{3.2, 2019, 78}, "Horror"));
        knn.add(new Point(new double[]{3.5, 2021, 82}, "Horror"));
        knn.add(new Point(new double[]{3.0, 2017, 70}, "Horror"));
        knn.add(new Point(new double[]{3.4, 2020, 75}, "Horror"));
        knn.add(new Point(new double[]{3.1, 2018, 68}, "Horror"));
        
        knn.add(new Point(new double[]{4.7, 2020, 92}, "SciFi"));
        knn.add(new Point(new double[]{4.9, 2021, 98}, "SciFi"));
        knn.add(new Point(new double[]{4.5, 2019, 88}, "SciFi"));
        knn.add(new Point(new double[]{4.6, 2022, 95}, "SciFi"));
        knn.add(new Point(new double[]{4.4, 2018, 85}, "SciFi"));
        
        System.out.println("=== Movie Genre Classifier ===");
        System.out.println("Training samples: " + knn.data.size());
        
        // Test predictions
        double[][] tests = {
            {4.5, 2023, 90},
            {3.5, 2015, 60},
            {4.9, 2024, 99}
        };
        
        System.out.println("\n--- Test Results ---");
        for (double[] t : tests) {
            String g = knn.predict(t, 5);
            System.out.printf("Input: [%.1f, %d, %.0f] -> %s%n", t[0], (int)t[1], t[2], g);
        }
    }
}