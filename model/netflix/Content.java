package model.netflix;

public class Content {

    public String type;
    public String title;
    public double rating;

    public Content(String type, String title, double rating) {
        this.type = type;
        this.title = title;
        this.rating = rating;
    }

    @Override
    public String toString() {
        return title + " ★ " + rating;
    }
}