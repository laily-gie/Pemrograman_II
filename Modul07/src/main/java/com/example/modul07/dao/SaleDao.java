package com.example.modul07.dao;

import com.example.modul07.model.Sale;
import javafx.collections.ObservableList;

public interface SaleDao {
    void addSale(Sale sale);

    ObservableList<Sale> findAllSales();

    void updateSale(Sale sale);

    void deleteSale(int saleID);
}
