package com.example.modul07.dao.impl;

import com.example.modul07.config.DatabaseConnection;
import com.example.modul07.dao.SaleDao;
import com.example.modul07.model.Book;
import com.example.modul07.model.Customer;
import com.example.modul07.model.Sale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class SaleDaoImpl implements SaleDao {
    @Override
    public void addSale(Sale sale) {
        String query = "INSERT INTO sales (quantity, total_price, sale_date, customer_id, book_id) VALUES (?, ?, ?, ?, ?)";

        try(Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, sale.getQuantity());
            pstmt.setDouble(2, sale.getTotalPrice());
            pstmt.setDate(3, Date.valueOf(sale.getDate()));
            pstmt.setInt(4, sale.getCustomer().getCustomerID());
            pstmt.setInt(5, sale.getBook().getBookID());

            pstmt.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
    public ObservableList<Sale> findAllSales() {
        ObservableList<Sale> list = FXCollections.observableArrayList();
        String query = "SELECT sales.*, customers.name, customers.email, customers.phone, " +
                "books.title, books.author, books.price, books.stock " +
                "FROM sales " +
                "JOIN customers ON sales.customer_id = customers.customer_id " +
                "JOIN books ON sales.book_id = books.book_id";

        try (Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(query)){

            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getInt("customer_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phone")

                        );

                Book book = new Book(
                        rs.getInt("book_id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price"),
                        rs.getInt("stock")
                        );

                list.add(new Sale(
                        rs.getInt("sale_id"),
                        customer,
                        book,
                        rs.getInt("quantity"),
                        rs.getDouble("total_price"),
                        rs.getString("sale_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateSale(Sale sale) {
        String query = "UPDATE sales SET quantity = ?, total_price = ?, sale_date = ?, customer_id = ?, book_id = ? WHERE sale_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, sale.getQuantity());
            pstmt.setDouble(2, sale.getTotalPrice());
            pstmt.setDate(3, Date.valueOf(sale.getDate()));
            pstmt.setInt(4, sale.getCustomer().getCustomerID());
            pstmt.setInt(5, sale.getBook().getBookID());
            pstmt.setInt(6, sale.getSaleID());

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteSale(int saleID) {
        String query = "DELETE FROM sales WHERE sale_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement(query)){

            pstmt.setInt(1, saleID);
            pstmt.executeUpdate();
        } catch (SQLException e){
            e.printStackTrace();
        }

    }
}
