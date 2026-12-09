package com.example.modul07.controller;

import com.example.modul07.model.Book;
import com.example.modul07.model.Customer;
import com.example.modul07.model.Sale;
import com.example.modul07.service.BookService;
import com.example.modul07.service.CustomerService;
import com.example.modul07.service.SaleService;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.beans.property.SimpleObjectProperty;

public class SaleController {
    private final SaleService saleService = new SaleService();
    private final CustomerService customerService = new CustomerService();
    private final BookService bookService = new BookService();

    @FXML private ComboBox<Customer> customerComboBox;
    @FXML private ComboBox<Book> bookComboBox;
    @FXML private TextField quantityField;
    @FXML private DatePicker saleDate;
    @FXML private TableView<Sale> saleTable;
    @FXML private TextField totalPriceField;



    @FXML private TableColumn<Sale, Integer> quantityColumn;
    @FXML private TableColumn<Sale, Double> priceColumn;
    @FXML private TableColumn<Sale, Double> totalPriceColumn;
    @FXML private TableColumn<Sale, String> dateColumn;
    @FXML private TableColumn<Sale, Book> bookColumn;
    @FXML private TableColumn<Sale, String> customerEmailColumn;

    public void refreshData(){
        saleTable.setItems(saleService.findAllSales());

        customerComboBox.setItems(
                customerService.findAllCustomers()
        );

        bookComboBox.setItems(
                bookService.findAllBooks()
        );
    }

    private void showAlert(Alert.AlertType type, String message){
        Alert alert = new Alert(type);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields(){
        customerComboBox.setValue(null);
        bookComboBox.setValue(null);
        quantityField.clear();
        saleDate.setValue(null);
        saleTable.getSelectionModel().clearSelection();
        totalPriceField.clear();
    }

    @FXML
    public void initialize(){
        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity")
        );

        priceColumn.setCellValueFactory(
                cellData -> new SimpleObjectProperty<>(cellData.getValue().getBook().getPrice())
        );

        customerEmailColumn.setCellValueFactory(
                cellData -> new SimpleObjectProperty<>(cellData.getValue().getCustomer().getEmail())
        );
        totalPriceColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalPrice")
        );

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date")
        );

        bookColumn.setCellValueFactory(
                new PropertyValueFactory<>("book")
        );

        refreshData();
    }

    @FXML
    public void handleAddSale(){
        try{
            Customer customer = customerComboBox.getValue();
            Book book = bookComboBox.getValue();

            if (customer == null || book == null){
                showAlert(Alert.AlertType.WARNING, "Anda harus memasukkan data pelanggan dan buku!");
                return;
            }

            int quantity = Integer.parseInt(quantityField.getText());
            if (quantity <= 0){
                showAlert(Alert.AlertType.WARNING, "Jumlah pembelian tidak valid, masukkan nilai yang sesuai!");
                return;
            }
            double totalPrice = quantity * book.getPrice();


            totalPriceField.setText(String.valueOf(totalPrice));
            if(saleDate.getValue() == null){
                showAlert(Alert.AlertType.WARNING, "Anda harus memasukkan tanggal penjualan!");
                return;
            }

            Sale sale = new Sale(
                    0,
                    customer,
                    book,
                    quantity,
                    totalPrice,
                    saleDate.getValue().toString()
            );

            saleService.addSale(sale);
            refreshData();
            clearFields();
            showAlert(Alert.AlertType.INFORMATION, "Data penjualan berhasil ditambahkan!");

        } catch (NumberFormatException e){
            showAlert(Alert.AlertType.ERROR, "Jumlah pembelian tidak valid, masukkan angka!");
        } catch (IllegalArgumentException e){
            showAlert(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    public void handleEditSale(){
        Sale selected = saleTable.getSelectionModel().getSelectedItem();

        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Anda harus memilih penjualan mana yang ingin diedit!");
            return;
        }

        try {
            Customer customer = customerComboBox.getValue();
            Book book = bookComboBox.getValue();

            if (customer == null || book == null){
                showAlert(Alert.AlertType.WARNING, "Anda harus memasukkan data pelanggan dan buku!");
                return;
            }

            if (saleDate.getValue() == null){
                showAlert(Alert.AlertType.WARNING, "Anda harus memasukkan tanggal penjualan!");
                return;
            }



            int quantity = Integer.parseInt(quantityField.getText());
            if (quantity <= 0){
                showAlert(Alert.AlertType.WARNING, "Jumlah pembelian tidak valid, masukkan nilai yang sesuai!");
                return;
            }

            double totalPrice = quantity * book.getPrice();
            totalPriceField.setText(String.valueOf(totalPrice));

            Sale sale = new Sale(
                    selected.getSaleID(),
                    customer,
                    book,
                    quantity,
                    totalPrice,
                    saleDate.getValue().toString()
            );

            saleService.updateSale(sale);
            refreshData();
            clearFields();

            showAlert(Alert.AlertType.INFORMATION,"Data penjualan berhasil diperbarui!");
        } catch (NumberFormatException e){
            showAlert(Alert.AlertType.ERROR,"Jumlah pembelian harus berupa angka!");
        } catch (IllegalArgumentException e){
            showAlert(Alert.AlertType.ERROR, e.getMessage());
        }
    }

    @FXML
    private void handleDeleteSale(){
        Sale selected = saleTable.getSelectionModel().getSelectedItem();

        if(selected == null){
            showAlert(Alert.AlertType.WARNING, "Silahkan pilih data penjualan yang ingin anda hapus!");
            return;
        }

        saleService.deleteSale(selected.getSaleID());
        refreshData();
        clearFields();

        showAlert(Alert.AlertType.INFORMATION, "Data penjualan telah dihapus!");
    }
}