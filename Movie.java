public class Movie {

    // 1. Define private attributes
    private int id;
    private String title;
    private double rating;

    // 2. Create constructor
    public Movie(int id, String title, double rating) {

        if (rating < 0 || rating > 10) {
            throw new IllegalArgumentException(
                    "Rating must be between 0 and 10"
            );
        }

        this.id = id;
        this.title = title;
        this.rating = rating;
    }

    // 3. Create getters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public double getRating() {
        return rating;
    }

    // 4. Display movie details
    public void displayDetails() {

        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Rating: " + rating);
        System.out.println("-------------------");
    }
}
