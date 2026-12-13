package com.library.model;

public class Magazine extends LibraryItem implements Borrowable {
    private int issueNumber;
    private boolean borrowed;
    private String borrowedBy;

    public Magazine(String title, int issueNumber, int year) {
        super(title, year);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber < 1) {
            throw new IllegalArgumentException("Issue number must be at least 1");
        }
        this.issueNumber = issueNumber;
    }

    @Override
    public String getDetails() {
        return "Magazine: " + getTitle() + ", issue #" + issueNumber + ", year: " + getYear()
                + (borrowed ? " (borrowed by " + borrowedBy + ")" : " (available)");
    }

    @Override
    public String toString() {
        return super.toString() + " - issue " + issueNumber;
    }


    @Override
    public void borrow(String name) {
        if (borrowed) {
            throw new IllegalArgumentException("Already borrowed by " + borrowedBy);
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
}
