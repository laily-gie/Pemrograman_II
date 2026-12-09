package com.example.modul07.service;

import com.example.modul07.dao.BookDao;
import com.example.modul07.dao.impl.BookDaoImpl;
import com.example.modul07.model.Book;
import javafx.collections.ObservableList;

public class BookService {
    private final BookDao bookDao = new BookDaoImpl();

    public void addBook (Book book){
        validateBook(book);
        bookDao.addBook(book);
    }

    public ObservableList<Book> findAllBooks() {
        return bookDao.findAllBooks();
    }

    public void updateBook(Book book){
        validateBook(book);
        bookDao.updateBook(book);
    }

    public void deleteBook(int bookID){
        if (bookID <= 0){
            throw new IllegalArgumentException("Nilai Book ID tidak valid!");
        }
        bookDao.deleteBook(bookID);
    }

    private void validateBook(Book book){
        if (book == null){
            throw new IllegalArgumentException("Informasi mengenai buku tidak boleh kosong!");
        }

        if(book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Judul buku tidak boleh kosong!");
        }

        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new IllegalArgumentException("Nama Penulis tidak boleh kosong!");
        }

        if (book.getPrice() <= 0 ) {
            throw new IllegalArgumentException("Harga buku tidak boleh negatif dan tidak boleh bernilai 0!");
        }

        if (book.getStock() < 0){
            throw new IllegalArgumentException("Stock buku tidak boleh bernilai negatif");
        }
    }
}
