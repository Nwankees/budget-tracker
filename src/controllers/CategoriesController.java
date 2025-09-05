package controllers;

import application.BudgetTrackerUI;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import models.CategoryManager;
import models.CategoryRow;

import java.util.List;

public class CategoriesController {
    @FXML
    Button homeButton;
    @FXML
    private TableView<CategoryRow> categoriesTable;

    @FXML
    private TableColumn<CategoryRow, String> mainCategoryColumn;

    @FXML
    private TableColumn<CategoryRow, String> subCategoriesColumn;

    @FXML
    private Button addMainCategory;

    @FXML
    private Button addSubCategory;

    public void initialize() {
        mainCategoryColumn.setCellValueFactory(new PropertyValueFactory<>("mainCategory"));
        subCategoriesColumn.setCellValueFactory(new PropertyValueFactory<>("subCategories"));
        refreshTable();
        System.out.println("CategoriesController initialized. Current Main Categories: " + CategoryManager.getMainCategories());
    }

    public void refreshTable() {
        ObservableList<CategoryRow> rows = FXCollections.observableArrayList();

        for (String main : CategoryManager.getMainCategories()) {
            List<String> subs = CategoryManager.getSubCategories(main);
            String combined = String.join(", ", subs);
            rows.add(new CategoryRow(main, combined));
        }

        categoriesTable.setItems(rows);
        categoriesTable.refresh();
    }

    public void switchToHome() {
        application.BudgetTrackerUI.switchToHomeScene();
    }

    public void switchToAddMainCategory() {
        BudgetTrackerUI.switchToAddMainCategoryScene();
    }

    public void switchToAddSubCategory() {
        BudgetTrackerUI.switchToAddSubCategoryScene();
    }

}