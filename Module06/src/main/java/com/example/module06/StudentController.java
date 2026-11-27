package com.example.module06;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {
    @FXML
    private TableView<Student> studentTable;

    @FXML
    private TableColumn<Student, String> studentIDCol;

    @FXML
    private TableColumn<Student, String> nameCol;

    @FXML
    public void initialize(){
        studentIDCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentsList = FXCollections.observableArrayList(
                new Student(1, "Gimo", "0451"),
                new Student(2, "Jimuy", "0122"),
                new Student(3, "Silmi", "0353"),
                new Student(4, "Selme", "0344"),
                new Student(5, "Solmo", "0435"),
                new Student(6, "Tibi", "1646"),
                new Student(7, "Fanduy", "9607"),
                new Student(8, "Rizi", "4668"),
                new Student(9, "Aya", "9209"),
                new Student(10, "Narumi", "0432")
        );

        studentTable.setItems(studentsList);
    }
}