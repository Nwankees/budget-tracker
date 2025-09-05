package controllers;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import models.CategoryManager;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class AddSubCategoryController {

    @FXML private ComboBox<String> add_selectMainCategory;
    @FXML private TextField addText;
    @FXML private Button addButton;
    @FXML private Label addLabel;

    @FXML private ComboBox<String> remove_selectMainCategory;
    @FXML private ComboBox<String> remove_selectSubCategory;
    @FXML private Button removeButton;
    @FXML private Label removeLabel;

    public void initialize() {
        populateMainCategoryComboBoxes();
        remove_selectMainCategory.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) {
                populateRemoveSubCategoryComboBox(newVal);
            } else {
                remove_selectSubCategory.setItems(FXCollections.observableArrayList());
            }
        });
    }

    public void refreshComboBoxes() {
        populateMainCategoryComboBoxes();
        remove_selectSubCategory.setItems(FXCollections.observableArrayList());
        addLabel.setText("");
        removeLabel.setText("");
        addText.clear();
    }

    private void populateMainCategoryComboBoxes() {
        List<String> mainCategories = CategoryManager.getMainCategories();
        ObservableList<String> observableMainCategories = FXCollections.observableArrayList(mainCategories);

        add_selectMainCategory.setItems(observableMainCategories);
        remove_selectMainCategory.setItems(observableMainCategories);
        System.out.println("Main category ComboBoxes populated.");
    }

    private void populateRemoveSubCategoryComboBox(String selectedMainCategory) {
        List<String> subCategories = CategoryManager.getSubCategories(selectedMainCategory);
        ObservableList<String> observableSubCategories = FXCollections.observableArrayList(subCategories);
        remove_selectSubCategory.setItems(observableSubCategories);
        System.out.println("Subcategory ComboBox for '" + selectedMainCategory + "' populated.");
    }

    public void addSubCategory() {
        String selectedMainCategory = add_selectMainCategory.getSelectionModel().getSelectedItem();
        String subCategoriesText = addText.getText();

        if (selectedMainCategory == null || selectedMainCategory.isEmpty()) {
            addLabel.setText("Please select a main category.");
            return;
        }

        if (subCategoriesText.isBlank() || subCategoriesText.isEmpty()) {
            addLabel.setText("Subcategory text field cannot be empty.");
            return;
        }

        List<String> subCategoriesToAdd = Arrays.asList(subCategoriesText.split("\\s*,\\s*"));
        boolean anyAdded = false;
        StringBuilder addSummary = new StringBuilder();

        for (String subCategory : subCategoriesToAdd) {
            String trimmedSubCategory = subCategory.trim();
            if (trimmedSubCategory.isEmpty()) {
                continue;
            }

            CategoryManager.addSubCategory(selectedMainCategory, trimmedSubCategory);
            addSummary.append("Added '").append(trimmedSubCategory).append("'.\n");
            anyAdded = true;
        }

        if (anyAdded) {
            addLabel.setText("Add process complete.\n" + addSummary.toString());
            addText.clear();
            String currentRemoveMainCat = remove_selectMainCategory.getSelectionModel().getSelectedItem();
            if (currentRemoveMainCat != null && currentRemoveMainCat.equals(selectedMainCategory)) {
                populateRemoveSubCategoryComboBox(currentRemoveMainCat);
            }
        } else {
            addLabel.setText("No new subcategories were added.\n" + addSummary.toString());
        }
        System.out.println("Current Categories: " + CategoryManager.getCategories());
    }

    public void removeSubCategory() {
        String selectedMainCategory = remove_selectMainCategory.getSelectionModel().getSelectedItem();
        String selectedSubCategory = remove_selectSubCategory.getSelectionModel().getSelectedItem();

        if (selectedMainCategory == null || selectedMainCategory.isEmpty()) {
            removeLabel.setText("Please select a main category.");
            return;
        }
        if (selectedSubCategory == null || selectedSubCategory.isEmpty()) {
            removeLabel.setText("Please select a subcategory to remove.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirm Subcategory Removal");
        alert.setHeaderText("Remove Subcategory: " + selectedSubCategory + " from " + selectedMainCategory + "?");
        alert.setContentText("Are you sure you want to permanently remove '" + selectedSubCategory + "'?");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() && result.get() == ButtonType.OK) {
            boolean removed = CategoryManager.removeSubCategory(selectedMainCategory, selectedSubCategory);
            if (removed) {
                removeLabel.setText("Removed '" + selectedSubCategory + "' from '" + selectedMainCategory + "'!");
                populateRemoveSubCategoryComboBox(selectedMainCategory);
            } else {
                removeLabel.setText("Cannot remove '" + selectedSubCategory + "' as it has associated transactions.");
            }
            System.out.println("Current Categories: " + CategoryManager.getCategories());
        } else {
            removeLabel.setText("Removal cancelled.");
        }
    }
}