package com.example.modul07.model;

public class Sale {
    private int saleID;
    private Customer customer;
    private Book book;
    private int quantity;
    private double totalPrice;
    private String date;

    public Sale(int saleID, Customer customer, Book book, int quantity, double totalPrice, String date){
        this.saleID = saleID;
        this.customer = customer;
        this.book = book;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.date = date;
    }
    public int getSaleID() {
        return saleID;
    }

    public void setSaleID(int saleID){
        this.saleID = saleID;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
