package com.client.controller;

import com.client.model.Patient;
import com.client.service.PatientService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class PatientController {

    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, Long> idColumn;
    @FXML private TableColumn<Patient, String> nameColumn;
    @FXML private TableColumn<Patient, LocalDate> birthDateColumn;
    @FXML private TableColumn<Patient, String> diagnosisColumn;

    @FXML private TextField nameField;
    @FXML private DatePicker birthDatePicker;
    @FXML private TextField diagnosisField;

    private final PatientService patientService = new PatientService();
    private final ObservableList<Patient> patientList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        birthDateColumn.setCellValueFactory(new PropertyValueFactory<>("birthDate"));
        diagnosisColumn.setCellValueFactory(new PropertyValueFactory<>("diagnosis"));

        patientTable.setItems(patientList);

        patientTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                populateForm(newSelection);
            }
        });

        loadPatients();
    }

    private void loadPatients() {
        try {
            List<Patient> patients = patientService.getAllPatients();
            patientList.setAll(patients);
        } catch (Exception e) {
            showError("Error loading patients: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleAdd() {
        if (!validateInput()) return;

        Patient patient = new Patient(null, nameField.getText(), birthDatePicker.getValue(), diagnosisField.getText());
        try {
            patientService.createPatient(patient);
            loadPatients();
            handleClear();
        } catch (Exception e) {
            showError("Error creating patient: " + e.getMessage());
        }
    }

    @FXML
    private void handleUpdate() {
        Patient selected = patientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No patient selected");
            return;
        }
        if (!validateInput()) return;

        selected.setName(nameField.getText());
        selected.setBirthDate(birthDatePicker.getValue());
        selected.setDiagnosis(diagnosisField.getText());

        try {
            patientService.updatePatient(selected);
            loadPatients();
            handleClear();
        } catch (Exception e) {
            showError("Error updating patient: " + e.getMessage());
        }
    }

    @FXML
    private void handleDelete() {
        Patient selected = patientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("No patient selected");
            return;
        }

        try {
            patientService.deletePatient(selected.getId());
            loadPatients();
            handleClear();
        } catch (Exception e) {
            showError("Error deleting patient: " + e.getMessage());
        }
    }

    @FXML
    private void handleRefresh() {
        loadPatients();
    }

    @FXML
    private void handleClear() {
        patientTable.getSelectionModel().clearSelection();
        nameField.clear();
        birthDatePicker.setValue(null);
        diagnosisField.clear();
    }

    private void populateForm(Patient patient) {
        nameField.setText(patient.getName());
        birthDatePicker.setValue(patient.getBirthDate());
        diagnosisField.setText(patient.getDiagnosis());
    }

    private boolean validateInput() {
        if (nameField.getText() == null || nameField.getText().trim().isEmpty()) {
            showError("Name is required");
            return false;
        }
        if (birthDatePicker.getValue() == null) {
            showError("Birth Date is required");
            return false;
        }
        if (diagnosisField.getText() == null || diagnosisField.getText().trim().isEmpty()) {
            showError("Diagnosis is required");
            return false;
        }
        return true;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
