package com.chethana.restaurant_management_system.controllers;

import com.chethana.restaurant_management_system.bo.custom.CustomerBO;
import com.chethana.restaurant_management_system.bo.custom.impl.CustomerBOImpl;
import com.chethana.restaurant_management_system.dto.CustomerDTO;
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
import java.util.ArrayList;
import java.util.List;
import javafx.event.ActionEvent;

public class CustomerController {
    @FXML private TableView<com.chethana.restaurant_management_system.dto.CustomerDTO> customerTable;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.CustomerDTO, Integer> colCustomerId;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.CustomerDTO, String> colCustomerCode;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.CustomerDTO, String> colName;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.CustomerDTO, String> colEmail;
    @FXML private TableColumn<com.chethana.restaurant_management_system.dto.CustomerDTO, String> colContact;
    @FXML private TextField searchField;

    private final CustomerBO customerBO = new CustomerBOImpl();
    
    @FXML
    public void initialize() {
        colCustomerId.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getCustomerId()).asObject());
        colCustomerCode.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCustomerCode()));
        colName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        colEmail.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
        colContact.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getContact()));

        customerTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        refreshTable();
    }

    public void refreshTable() {
        try {
            ArrayList<com.chethana.restaurant_management_system.dto.CustomerDTO> dtoList = customerBO.getAllCustomers();
            ArrayList<com.chethana.restaurant_management_system.dto.CustomerDTO> modelList = new ArrayList<>();

            for (com.chethana.restaurant_management_system.dto.CustomerDTO dto : dtoList) {
                modelList.add(new com.chethana.restaurant_management_system.dto.CustomerDTO(
                        dto. getCustomerId(),
                        dto.getCustomerCode(),
                        dto.getName(),
                        dto.getEmail(),
                        dto.getContact()
                ));
            }

            customerTable.setItems(FXCollections.observableArrayList(modelList));

        } catch (SQLException | ClassNotFoundException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void handleSearch(KeyEvent event) {
        filterTable();
    }

    private void filterTable() {
        try {
            String search = searchField.getText().trim();
            ArrayList<com.chethana.restaurant_management_system.dto.CustomerDTO> dtolist;
            if (search.isEmpty()) {
                dtolist = customerBO.getAllCustomers();
            } else {
                dtolist = customerBO.searchCustomers(search);
            }
            customerTable.setItems(FXCollections.observableArrayList(dtolist));
        } catch (SQLException | ClassNotFoundException e) {
            showError(e.getMessage());
        }
    }

    @FXML
    public void handleAddCustomer() {
        openForm(null);
    }

    @FXML
    public void handleEditCustomer() {
        com.chethana.restaurant_management_system.dto.CustomerDTO selected = customerTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a customer");
            return;
        }
        openForm(selected);
    }

    @FXML
    public void handleDeleteCustomer() {
        com.chethana.restaurant_management_system.dto.CustomerDTO selected = customerTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a customer");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirm Delete");
        confirm.setHeaderText("Delete Customer");
        confirm.setContentText("Are you sure you want to delete " + selected.getName() + "?");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    if (customerBO.deleteCustomer(selected.getCustomerId())) {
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

    private void openForm(com.chethana.restaurant_management_system.dto.CustomerDTO customer) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/chethana/restaurant_management_system/customer_form.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            CustomerFormController controller = loader.getController();
            controller.setCustomerController(this);
            if (customer != null) controller.setEditMode(customer);
            stage.showAndWait();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).showAndWait();
    }

    @FXML
    public void handlePrint(ActionEvent event) {
        try{
            customerBO.printCustomerReport();
        }catch (Exception e){}
    }
}