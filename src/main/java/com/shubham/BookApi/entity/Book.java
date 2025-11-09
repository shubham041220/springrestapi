package com.shubham.BookApi.entity;

public class Book {
    private String author;
    private String title;
    private Double price;
    private Long id;

    public  Book(){

    }

    public Book(String author, String title, Double price, Long id) {
        this.author = author;
        this.title = title;
        this.price = price;
        this.id = id;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
