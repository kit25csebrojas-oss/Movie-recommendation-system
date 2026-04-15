
import java.util.*;

class Movie {

    String name;
    double rating;
    int views;

    Movie(String name, double rating, int views) {
        this.name = name;
        this.rating = rating;
        this.views = views;
    }
}

public class MovieRecommendationSystem {

    static ArrayList<Movie> movies = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static boolean compare(Movie a, Movie b) {
        if (a.rating > b.rating) {
            return true;
        } else if (a.rating == b.rating && a.views > b.views) {
            return true;
        }
        return false;
    }

    static void swap(int i, int j) {
        Movie temp = movies.get(i);
        movies.set(i, movies.get(j));
        movies.set(j, temp);
    }

    static void heapify(int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && compare(movies.get(left), movies.get(largest))) {
            largest = left;
        }

        if (right < n && compare(movies.get(right), movies.get(largest))) {
            largest = right;
        }

        if (largest != i) {
            swap(i, largest);
            heapify(n, largest);
        }
    }

    static void heapSort() {
        int n = movies.size();

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(n, i);
        }

        for (int i = n - 1; i >= 0; i--) {
            swap(0, i);
            heapify(i, 0);
        }
    }

    static void insertData() {
        System.out.print("Enter movie name: ");
        String name = sc.next();

        System.out.print("Enter rating: ");
        double rating = sc.nextDouble();

        System.out.print("Enter views: ");
        int views = sc.nextInt();

        movies.add(new Movie(name, rating, views));
    }

    static void display() {
        System.out.println("\nMovies (Top Ranked First):");
        for (int i = movies.size() - 1; i >= 0; i--) {
            Movie m = movies.get(i);
            System.out.println(m.name + " | " + m.rating + " | " + m.views);
        }
    }

    static void searchData() {
        System.out.print("Enter movie name to search: ");
        String key = sc.next();

        for (Movie m : movies) {
            if (m.name.equalsIgnoreCase(key)) {
                System.out.println("Found: " + m.name + " | " + m.rating + " | " + m.views);
                return;
            }
        }
        System.out.println("Movie not found!");
    }

    public static void main(String[] args) {

        int choice;

        while (true) {
            System.out.println("\n1.Insert");
            System.out.println("2.Display");
            System.out.println("3.Sort");
            System.out.println("4.Search");
            System.out.println("5.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertData();
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    heapSort();
                    nb System
                    .out.println("Sorted Successfully!");
                    break;
                case 4:
                    searchData();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
