package booleanuk.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {

    // TODO:
    // - print all books
    // - create new book
    // - search for book by author

    List<Book> books = null;

    public Library() {

        books = new ArrayList<>(10);

        books.add(new Book("My Java Book", "Guybrush Threepwood", 2025));
        books.add(new Book("My Python Book", "LeChack", 2024));
        books.add(new Book("My PHP Book", "Elein", 2023));
    }

    public void printBooks() {

        System.out.println(books);
    }

    public void createNewBook() {

        Scanner sc = new Scanner(System.in);

        System.out.print("New Book:\n------------------\n\n");

        System.out.print("Title: ");
        String title = sc.nextLine();

        System.out.print("Author: ");
        String author = sc.nextLine();

        System.out.print("Year of Publications: ");
        String strYearOfPub = sc.nextLine();
        int yearOfPub = Integer.valueOf(strYearOfPub);

        Book book = new Book(title, author, yearOfPub);
        books.add(book);
    }

    public List<Book> getBooksByAuthor(String authorQuery) { // authorQuery = 'l'

//        List<Book> filteredBooks = new ArrayList<>();
//
//        for (Book book : books)
//            if (book.author.toLowerCase().contains(authorQuery.toLowerCase()))
//                filteredBooks.add(book);
//
//        return filteredBooks;

        return books.stream()
                    .filter(book -> book.author.toLowerCase().contains(authorQuery.toLowerCase()))
                .toList();
    }
}
