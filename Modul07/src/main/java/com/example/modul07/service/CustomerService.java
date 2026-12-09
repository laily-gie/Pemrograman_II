package com.example.modul07.service;

import com.example.modul07.dao.CustomerDao;
import com.example.modul07.model.Customer;
import javafx.collections.ObservableList;
import com.example.modul07.dao.impl.CustomerDaoImpl;

public class CustomerService {
    private final CustomerDao customerDao = new CustomerDaoImpl();

    public void addCustomer(Customer customer){
        validateCustomer(customer);
        customerDao.addCustomer(customer);
    }

    public ObservableList<Customer> findAllCustomers(){
        return customerDao.findAllCustomers();
    }

    public void updateCustomer(Customer customer){
        validateCustomer(customer);
        customerDao.updateCustomer(customer);
    }

    public void deleteCustomer(int customerID){
        customerDao.deleteCustomer(customerID);
    }

    private void validateCustomer(Customer customer) {
        if (customer.getName() == null || customer.getName().isBlank() ||
                customer.getEmail() == null || customer.getEmail().isBlank() ||
                customer.getPhone() == null || customer.getPhone().isBlank()) {

            throw new IllegalArgumentException("All customer field must be filled.");
        }
    }
}
