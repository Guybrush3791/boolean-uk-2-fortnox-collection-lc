package booleanuk.library;

public class Book {

    String title;
    String author;
    int yearOfPub;

    public Book(String title, String author, int yearOfPub) {

        this.title = title;
        this.author = author;
        this.yearOfPub = yearOfPub;
    }

    @Override
    public String toString() {

        return title + " - " + author + " (" + yearOfPub + ")";
    }
}
