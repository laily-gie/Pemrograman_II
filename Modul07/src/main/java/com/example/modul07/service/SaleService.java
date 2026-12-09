package com.example.modul07.service;

import com.example.modul07.dao.SaleDao;
import com.example.modul07.dao.impl.SaleDaoImpl;
import com.example.modul07.model.Sale;
import javafx.collections.ObservableList;

public class SaleService {
    private final SaleDao saleDao = new SaleDaoImpl();

    public void addSale(Sale sale){
        validateSale(sale);
        saleDao.addSale(sale);
    }

    public ObservableList<Sale> findAllSales(){
        return saleDao.findAllSales();
    }

    public void updateSale(Sale sale){
        validateSale(sale);
        saleDao.updateSale(sale);
    }

    public void deleteSale(int saleID){
        if (saleID <= 0){
            throw new IllegalArgumentException("Sale ID yang anda masukkan tidak valid!");
        }
        saleDao.deleteSale(saleID);
    }

    private void  validateSale(Sale sale){
        if (sale == null){
            throw new IllegalArgumentException("Informasi mengenai penjualan harus diisi!");
        }

        if (sale.getCustomer() == null){
            throw new IllegalArgumentException("Anda harus memilih kustomer!");
        }

        if (sale.getBook() == null){
            throw new IllegalArgumentException("Anda harus memilih salah satu buku!");
        }

        if (sale.getQuantity() <= 0){
            throw new IllegalArgumentException("Jumlah buku harus lebih dari 0!");
        }

        if(sale.getTotalPrice() <= 0){
            throw new IllegalArgumentException("Total harga tidak valid!");
        }

        if (sale.getDate() == null || sale.getDate().isBlank()){
            throw new IllegalArgumentException("Anda harus mengisi tanggal penjualan!");
        }
    }
}
