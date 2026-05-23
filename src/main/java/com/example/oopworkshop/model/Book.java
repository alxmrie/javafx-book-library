package com.example.oopworkshop.model;

import javafx.beans.property.*;

public class Book {
    private final StringProperty title = new SimpleStringProperty();
    private final StringProperty author = new SimpleStringProperty();
    private final IntegerProperty year = new SimpleIntegerProperty();

    public Book(String title, String author, int year) {
        this.title.set(title);
        this.author.set(author);
        this.year.set(year);
    }

    public StringProperty titleProperty() { return title; }
    public StringProperty authorProperty() { return author; }
    public IntegerProperty yearProperty() { return year; }

    public String getTitle() { return title.get(); }
    public String getAuthor() { return author.get(); }
    public int getYear() { return year.get(); }

    public void setTitle(String title) { this.title.set(title); }
    public void setAuthor(String author) { this.author.set(author); }
    public void setYear(int year) { this.year.set(year); }
}
