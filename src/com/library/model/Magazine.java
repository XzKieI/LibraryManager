package com.library.model;

public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, int issueNumber, int year) {
        super(title, year);
        setIssueNumber(issueNumber);
    }

    public int getIssueNumber() { return issueNumber; }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber < 1) {
            throw new IllegalArgumentException("Issue number must be at least 1");
        }
        this.issueNumber = issueNumber;
    }

    @Override
    public String getDetails() {
        return "Magazine: " + getTitle() + ", issue #" + issueNumber + ", year: " + getYear();
    }

    @Override
    public String toString() {
        return super.toString() + " - issue " + issueNumber;
    }
}
