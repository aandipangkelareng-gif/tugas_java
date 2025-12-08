package com.example.studentapp.controller;

import com.example.studentapp.model.Student;
import com.example.studentapp.service.StudentService;
import javafx.collections.*;
import javafx.collections.transformation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MainController {

    @FXML private TextField npmField;
    @FXML private TextField nameField;
    @FXML private TextField gpaField;
    @FXML private TextField searchField;

    @FXML private TableView<Student> tableView;
    @FXML private TableColumn<Student,String> colNpm;
    @FXML private TableColumn<Student,String> colName;
    @FXML private TableColumn<Student,Double> colGpa;
    @FXML private TableColumn<Student,Void> colEdit;
    @FXML private TableColumn<Student,Void> colDelete;

    private final StudentService service = new StudentService();
    private final ObservableList<Student> data = FXCollections.observableArrayList();
    private Student editing = null;

    @FXML
    public void initialize(){
        colNpm.setCellValueFactory(c -> c.getValue().npmProperty());
        colName.setCellValueFactory(c -> c.getValue().nameProperty());
        colGpa.setCellValueFactory(c -> c.getValue().gpaProperty().asObject());

        setupEditButton();
        setupDeleteButton();

        FilteredList<Student> filtered = new FilteredList<>(data, p -> true);
        searchField.textProperty().addListener((o,old,v)->{
            filtered.setPredicate(s->{
                if(v==null||v.isEmpty()) return true;
                return s.getName().toLowerCase().contains(v.toLowerCase());
            });
        });
        SortedList<Student> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(tableView.comparatorProperty());
        tableView.setItems(sorted);
    }

    private void setupEditButton(){
        colEdit.setCellFactory(col -> new TableCell<>(){
            private final Button btn = new Button("Edit");
            {
                btn.setOnAction(e->{
                    Student s = getTableView().getItems().get(getIndex());
                    editing = s;
                    npmField.setText(s.getNpm());
                    nameField.setText(s.getName());
                    gpaField.setText(String.valueOf(s.getGpa()));
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty){
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });
    }

    private void setupDeleteButton(){
        colDelete.setCellFactory(col -> new TableCell<>(){
            private final Button btn = new Button("Del");
            {
                btn.setOnAction(e->{
                    Student s = getTableView().getItems().get(getIndex());
                    data.remove(s);
                    service.delete(s.getNpm());
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty){
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });
    }

    @FXML
    private void onAddClicked(ActionEvent e){
        try{
            String npm = npmField.getText();
            String name = nameField.getText();
            double gpa = Double.parseDouble(gpaField.getText());

            if(editing != null){
                editing.update(name,gpa);
                tableView.refresh();
                editing = null;
            } else {
                data.add(service.create(npm,name,gpa));
            }

            npmField.clear(); nameField.clear(); gpaField.clear();
        }catch(Exception ex){
            new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
        }
    }
}
