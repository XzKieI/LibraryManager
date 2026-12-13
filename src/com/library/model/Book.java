package com.library.model;

public class Book extends LibraryItem implements Borrowable {
    private String author;
    private String genre;
    private boolean borrowed;
    private String borrowedBy;

    public Book(String title, String author, String genre, int year) {
        super(title, year);
        setAuthor(author);
        setGenre(genre);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }
        this.author = author.trim();
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            throw new IllegalArgumentException("Genre cannot be empty");
        }
        this.genre = genre.trim();
    }

    @Override
    public void borrow(String name) {
        if (borrowed) {
            throw new IllegalArgumentException("Already borrowed by" + borrowedBy);
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Borrower name cannot be empty");
        }
        borrowed = true;
        borrowedBy = name.trim();
    }

    @Override
    public void returnItem() {
        borrowed = false;
        borrowedBy = null;
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    public String getBorrowedBy() {
        return borrowedBy;
    }

    @Override
    public String getDetails() {
        return "Book: " + getTitle() + " by " + author + ", genre: " + genre
                + ", year: " + getYear()
                + (borrowed ? " (borrowed by " + borrowedBy + ")" : " (available)");
    }

    @Override
    public String toString() {
        return super.toString() + " - " + author;
    }
}
