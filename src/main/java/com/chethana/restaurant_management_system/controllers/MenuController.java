package com.chethana.restaurant_management_system.controllers;


import com.chethana.restaurant_management_system.bo.custom.MenuItemBO;
import com.chethana.restaurant_management_system.bo.custom.impl.MenuItemBOImpl;
import com.chethana.restaurant_management_system.dto.MenuItemDTO;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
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

public class MenuController {
    @FXML private TableView<MenuItemDTO> menuTable;
    @FXML private TableColumn<MenuItemDTO, Integer> colMenuItemId;
    @FXML private TableColumn<MenuItemDTO, String> colName;
    @FXML private TableColumn<MenuItemDTO, String> colCategory;
    @FXML private TableColumn<MenuItemDTO, String> colDescription;
    @FXML private TableColumn<MenuItemDTO, java.math.BigDecimal> colPrice;
    @FXML private TableColumn<MenuItemDTO, Boolean> colAvailability;
    @FXML private TextField searchField;
    @FXML private ComboBox<String> categoryFilter;

    private final MenuItemBO menuItemBO = new MenuItemBOImpl();

    @FXML
    public void initialize() {
        colMenuItemId.setCellValueFactory(cellData ->
                new SimpleIntegerProperty(cellData.getValue().getMenuItemId()).asObject());
        colName.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getName()));
        colCategory.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getCategory()));
        colDescription.setCellValueFactory(cellData ->
                new SimpleStringProperty(cellData.getValue().getDescription()));
        colPrice.setCellValueFactory(cellData ->
                new SimpleObjectProperty<>(cellData.getValue().getPrice()));
        colAvailability.setCellValueFactory(cellData ->
                new SimpleBooleanProperty(cellData.getValue().getAvailability()).asObject());

        colAvailability.setCellFactory(tc -> new TableCell<>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : (item ? "Yes" : "No"));
            }
        });

        menuTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        refreshTable();
        loadCategoryFilter();
    }

    public void refreshTable() {
        try {
            List<MenuItemDTO> list = menuItemBO.getAllMenus();
            menuTable.setItems(FXCollections.observableArrayList(list));
        } catch (SQLException | ClassNotFoundException e) {
            showError(e.getMessage());
        }
    }

    private void loadCategoryFilter() {
        categoryFilter.getItems().clear();
        categoryFilter.getItems().add("All Categories");
        categoryFilter.getItems().addAll(menuItemBO.getDistinctCategories());
        categoryFilter.setValue("All Categories");
    }

    @FXML
    public void handleSearch(KeyEvent event) {
        filterTable();
    }

    @FXML
    public void handleCategoryFilter() {
        filterTable();
    }

    private void filterTable() {
        try {
            String search = searchField.getText().trim();
            String category = categoryFilter.getValue();
            List<MenuItemDTO> list;
            if ("All Categories".equals(category)) {
                list = search.isEmpty()
                        ? menuItemBO.getAllMenus()
                        : menuItemBO.searchMenuItem(search);
            } else {
                list = menuItemBO.getMenusByCategory(category);
            }
            menuTable.setItems(FXCollections.observableArrayList(list));
        } catch (SQLException e) {
            showError(e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void handleAddMenuItem() {
        openForm(null);
    }

    @FXML
    public void handleEditMenuItem() {
        MenuItemDTO selected = menuTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a menu item");
            return;
        }
        openForm(selected);
    }

    @FXML
    public void handleDeleteMenuItem() {
        MenuItemDTO selected = menuTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Please select a menu item");
            return;
        }
        try {
            if (menuItemBO.deleteMenu(selected.getMenuItemId())) {
                refreshTable();
            }
        } catch (SQLException e) {
            showError(e.getMessage());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    private void openForm(MenuItemDTO menu) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(
                    "/com/chethana/restaurant_management_system/menu_form.fxml"
            ));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            MenuFormController controller = loader.getController();
            controller.setMenuController(this);
            if (menu != null) controller.setEditMode(menu);
            stage.showAndWait();
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showError(String msg) {
        new Alert(Alert.AlertType.ERROR, msg).showAndWait();
    }
}