import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        // 1. Create Scanner object
        Scanner scanner = new Scanner(System.in);

        // 2. Create ArrayList
        ArrayList<Movie> movies = new ArrayList<>();

        // 3. Define choice variable
        int choice = 0;

        // 4. Create do-while loop
        do {

            System.out.println("MOVIE DIRECTORY");
            System.out.println("1. Add movie");
            System.out.println("2. Remove movie");
            System.out.println("3. Filter movies by rating");
            System.out.println("4. Display all movies");
            System.out.println("5. Exit");

            try {

                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();

                switch (choice) {

                    // ADD MOVIE
                    case 1:

                        System.out.print("Enter movie ID: ");
                        int id = scanner.nextInt();

                        scanner.nextLine();

                        System.out.print("Enter movie title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter rating: ");
                        double rating = scanner.nextDouble();

                        // Check for duplicate IDs
                        boolean duplicate = false;

                        for (Movie movie : movies) {
                            if (movie.getId() == id) {
                                duplicate = true;
                                break;
                            }
                        }

                        if (duplicate) {
                            System.out.println(
                                    "Movie ID already exists"
                            );
                            break;
                        }

                        Movie newMovie = new Movie(
                                id, title, rating
                        );

                        movies.add(newMovie);

                        System.out.println(
                                "Movie added successfully"
                        );

                        break;

                    // REMOVE MOVIE
                    case 2:

                        System.out.print("Enter movie ID: ");
                        int removeId = scanner.nextInt();

                        boolean removed = false;

                        for (int i = 0; i < movies.size(); i++) {

                            if (movies.get(i).getId() == removeId) {

                                movies.remove(i);
                                removed = true;
                                break;
                            }
                        }

                        if (removed) {
                            System.out.println("Movie removed");
                        } else {
                            System.out.println("Movie not found");
                        }

                        break;

                    // FILTER MOVIES
                    case 3:

                        System.out.print("Enter minimum rating: ");
                        double minRating = scanner.nextDouble();

                        if (minRating < 0 || minRating > 10) {
                            throw new IllegalArgumentException(
                                    "Rating must be between 0 and 10"
                            );
                        }

                        boolean found = false;

                        for (Movie movie : movies) {

                            if (movie.getRating() >= minRating) {

                                movie.displayDetails();
                                found = true;
                            }
                        }

                        if (!found) {
                            System.out.println(
                                    "No matching movies found"
                            );
                        }

                        break;

                    // DISPLAY ALL MOVIES
                    case 4:

                        if (movies.isEmpty()) {

                            System.out.println("The list is empty");

                        } else {

                            for (Movie movie : movies) {

                                movie.displayDetails();

                            }
                        }

                        break;

                    // EXIT
                    case 5:

                        System.out.println("Goodbye!");
                        break;

                    default:

                        System.out.println("Invalid option");
                }

            } catch (InputMismatchException e) {

                System.out.println("Enter a valid number");
                scanner.nextLine();

            } catch (IllegalArgumentException e) {

                System.out.println(e.getMessage());

            }

        } while (choice != 5);

        scanner.close();
    }
}