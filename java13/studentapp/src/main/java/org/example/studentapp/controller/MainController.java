package org.example.studentapp.controller;

import org.example.studentapp.factory.StudentFactory;
import org.example.studentapp.model.Student;
import org.example.studentapp.model.ExchangeStudent;
import org.example.studentapp.model.ScholarshipStudent;
import org.example.studentapp.repository.StudentRepository;
import org.example.studentapp.service.StudentService;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;

public class MainController {

    @FXML private TextField npmField;
    @FXML private TextField nameField;
    @FXML private TextField gpaField;
    @FXML private TextField extraField;

    @FXML private ComboBox<String> typeCombo;

    @FXML private TableView<Student> table;
    @FXML private TableColumn<Student, String> colNpm;
    @FXML private TableColumn<Student, String> colName;
    @FXML private TableColumn<Student, Double> colGpa;
    @FXML private TableColumn<Student, String> colType;
    @FXML private TableColumn<Student, String> colExtra;

    private final ObservableList<Student> data = FXCollections.observableArrayList();

    private final StudentService service =
            new StudentService(new StudentRepository());

    @FXML
    public void initialize() {

        // Isi ComboBox
        typeCombo.getItems().addAll("REGULAR", "EXCHANGE", "SCHOLARSHIP");

        // Set TableView data list
        table.setItems(data);

        // === TABLECOLUMN CONFIG ===
        colNpm.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getNpm()));

        colName.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getName()));

        colGpa.setCellValueFactory(cell ->
                new SimpleObjectProperty<>(cell.getValue().getGpa()));

        colType.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getClass().getSimpleName().replace("Student", "")
                ));

        colExtra.setCellValueFactory(cell -> {
            Student s = cell.getValue();

            if (s instanceof ExchangeStudent es) {
                return new SimpleStringProperty(es.getHomeUniversity());
            }
            if (s instanceof ScholarshipStudent ss) {
                return new SimpleStringProperty(String.valueOf(ss.getScholarshipPercentage()));
            }
            return new SimpleStringProperty("-");
        });
    }

    @FXML
    private void onAddClicked() {

        String npm = npmField.getText();
        String name = nameField.getText();
        String gpaText = gpaField.getText();
        String extra = extraField.getText();
        String typeStr = typeCombo.getValue();

        try {
            double gpa = Double.parseDouble(gpaText);
            StudentFactory.Type type = StudentFactory.Type.valueOf(typeStr);

            Student s = service.createStudent(npm, name, gpa, type, extra);
            data.add(s); // tampil di tabel

            clearFields();

        } catch (Exception e) {
            showAlert(e.getMessage());
        }
    }

    private void clearFields() {
        npmField.clear();
        nameField.clear();
        gpaField.clear();
        extraField.clear();
        typeCombo.setValue(null);
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setContentText(msg);
        alert.show();
    }
}
