package com.example.modul07.model;

public class Book {
    private int bookID;
    private String title;
    private String author;
    private double price;
    private int stock;

    public Book(int bookID, String title, String author, double price, int stock){
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
    }

    public int getBookID() {
        return bookID;
    }

    public void setBookID(int bookID) {
        this.bookID = bookID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString(){
        return title;
    }
}
