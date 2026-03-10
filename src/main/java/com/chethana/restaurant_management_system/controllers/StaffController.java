package com.chethana.restaurant_management_system.controllers;


import com.chethana.restaurant_management_system.bo.custom.CustomerBO;
import com.chethana.restaurant_management_system.bo.custom.StaffBO;
import com.chethana.restaurant_management_system.bo.custom.impl.CustomerBOImpl;
import com.chethana.restaurant_management_system.bo.custom.impl.StaffBOImpl;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.List;

public class StaffController {
    @FXML private TableView<com.chethana.restaurant_management_system.dto.StaffDTO> staffTable;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.StaffDTO, Integer> colStaffId;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.StaffDTO, String> colStaffCode;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.StaffDTO, String> colName;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.StaffDTO, String> colEmail;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.StaffDTO, String> colContact;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.StaffDTO, String> colRole;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.StaffDTO, String> colStatus;
    @FXML private TextField searchField;
    @FXML private ComboBox<String> roleFilter;

    private final StaffBO staffBO = new StaffBOImpl();

    @FXML
    public void initialize() {
        colStaffId.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getStaffId()).asObject());
        colStaffCode.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStaffCode()));
        colName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        colEmail.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
        colContact.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getContact()));
        colRole.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRole()));
        colStatus.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getStatus()));

        staffTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        refreshTable();
        loadRoleFilter();
    }

    public void refreshTable() {
        try {
            List<com.chethana.restaurant_management_system.dto.StaffDTO> list = staffBO.getAllStaff();
            staffTable.setItems(FXCollections.observableArrayList(list));
        } catch (SQLException e) {
            showError(e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void loadRoleFilter() {
        roleFilter.getItems().clear();
        roleFilter.getItems().add("All Roles");
        roleFilter.getItems().addAll(staffBO.getDistinctRoles());
        roleFilter.setValue("All Roles");
    }

    @FXML
    public void handleSearch(KeyEvent event) {
        filterTable();
    }

    @FXML
    public void handleSearch() {
        filterTable();
    }

    private void filterTable() {
        try {
            String search = searchField.getText().trim();
            String role = roleFilter.getValue();
            List<com.chethana.restaurant_management_system.dto.StaffDTO> list;
            if ("All Roles".equals(role)) {
                list = search.isEmpty() ? staffBO.getAllStaff() : staffBO.searchStaff(search);
            } else {
                list = staffBO.getStaffByRole(role);
            }
            staffTable.setItems(FXCollections.observableArrayList(list));
        } catch (SQLException | ClassNotFoundException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void handleAddStaff() {
        openForm(null);
    }

    @FXML
    public void handleEditStaff() {
        com.chethana.restaurant_management_system.dto.StaffDTO selected = staffTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a staff member");
            return;
        }
        openForm(selected);
    }

    @FXML
    public void handleDeleteStaff() {
        com.chethana.restaurant_management_system.dto.StaffDTO selected = staffTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a staff member");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText("Delete Staff Member");
        confirm.setContentText("Are you sure you want to delete " + selected.getName() + "?");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    if (staffBO.deleteStaff(selected.getStaffId())) {
                        refreshTable();
                    }
                } catch (SQLException e) {
                    showError(e.getMessage());
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    private void openForm(com.chethana.restaurant_management_system.dto.StaffDTO staff) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/chethana/restaurant_management_system/staff_form.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            StaffFormController controller = loader.getController();
            controller.setStaffController(this);
            if (staff != null) controller.setEditMode(staff);
            stage.showAndWait();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).showAndWait();
    }
}