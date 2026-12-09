package com.example.modul07.controller;

import com.example.modul07.model.Book;
import com.example.modul07.service.BookService;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;


public class BookController {

    private final BookService bookService = new BookService();

    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField priceField;
    @FXML private TextField stockField;
    @FXML private TableView<Book> bookTable;
    @FXML private TableColumn<Book, String> titleColumn;
    @FXML private TableColumn<Book, String> authorColumn;
    @FXML private TableColumn<Book, Double> priceColumn;
    @FXML private TableColumn<Book, Integer> stockColumn;

    @FXML
    public void initialize() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stock"));

        refreshData();

        bookTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null){
                        titleField.setText(newValue.getTitle());
                        authorField.setText(newValue.getAuthor());
                        priceField.setText(String.valueOf(newValue.getPrice()));
                        stockField.setText(String.valueOf(newValue.getStock()));
                    }
                }
        );
    }

    public void refreshData() {
        ObservableList<Book> book = bookService.findAllBooks();
        bookTable.setItems(book);
    }

    private void clearFields() {
        titleField.clear();
        authorField.clear();
        priceField.clear();
        stockField.clear();
        bookTable.getSelectionModel().clearSelection();
    }

    private void showAlert(Alert.AlertType type, String message){
        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleAddBook() {
        try {
            Book book = new Book(
                    0,
                    titleField.getText(),
                    authorField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(stockField.getText())
            );

            bookService.addBook(book);
            refreshData();
            clearFields();

            showAlert(Alert.AlertType.INFORMATION, "Buku sudah berhasil ditambahkan!");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Anda harus memasukkan angka untuk data harga dan stock!");
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void handleEditBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Anda harus memilih buku yang ingin diedit!");
            return;
        }

        try {
            Book book = new Book(
                    selected.getBookID(),
                    titleField.getText(),
                    authorField.getText(),
                    Double.parseDouble(priceField.getText()),
                    Integer.parseInt(stockField.getText())
            );

            bookService.updateBook(book);
            refreshData();
            clearFields();

            showAlert(Alert.AlertType.INFORMATION, "Buku yang anda pilih berhasil diperbarui");
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Anda harus memasukkan angka untuk data harga dan stock!");
        } catch (IllegalArgumentException e) {
            showAlert(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void handleDeleteBook() {
        Book selected = bookTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Silahkan pilih buku yang ingin anda hapus");
            return;
        }

        bookService.deleteBook(selected.getBookID());
        refreshData();
        clearFields();

        showAlert(Alert.AlertType.INFORMATION, "Buku yang anda pilih berhasil dihapus");
    }
}
