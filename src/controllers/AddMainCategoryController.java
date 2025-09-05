package controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import models.CategoryManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class AddMainCategoryController {

    @FXML private TextField addText;
    @FXML private TextField removeText;
    @FXML private Button addButton;
    @FXML private Button removeButton;
    @FXML private Label addLabel;
    @FXML private Label removeLabel;

    public void addMainCategory() {
        if (addText.getText().isBlank() || addText.getText().isEmpty()) {
            addLabel.setText("The Text Field Cannot Be Empty");
        }
        else {
            String text = addText.getText();
            List<String> categoriesToAdd = Arrays.asList(text.split("\\s*,\\s*"));
            boolean anyAdded = false;
            for (String category : categoriesToAdd) {
                String trimmedCategory = category.trim();
                if (!trimmedCategory.isEmpty()) {
                    CategoryManager.addMainCategory(trimmedCategory);
                    anyAdded = true;
                }
            }
            if (anyAdded) {
                addLabel.setText("Added!");
                addText.clear();
            } else {
                addLabel.setText("No new categories were added.");
            }
            System.out.println("Current Main Categories: " + CategoryManager.getMainCategories());
        }
    }

    public void removeMainCategory() {
        if (removeText.getText().isBlank() || removeText.getText().isEmpty()) {
            removeLabel.setText("The Text Field Cannot Be Empty");
            return;
        }

        String text = removeText.getText();
        List<String> categoriesToRemove = Arrays.asList(text.split("\\s*,\\s*"));
        StringBuilder removalSummary = new StringBuilder();
        boolean anyAttemptedRemoval = false; // Track if any removal was attempted

        for (String category : categoriesToRemove) {
            String trimmedCategory = category.trim();
            if (trimmedCategory.isEmpty()) {
                continue;
            }
            anyAttemptedRemoval = true;

            // Check if the category exists before asking for confirmation
            if (!CategoryManager.getMainCategories().contains(trimmedCategory)) {
                removalSummary.append("Category '").append(trimmedCategory).append("' not found.\n");
                continue;
            }

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirm Category Removal");
            alert.setHeaderText("Remove Main Category: " + trimmedCategory + "?");
            alert.setContentText("Removing '" + trimmedCategory + "' will also permanently remove ALL its associated subcategories. Are you sure you want to proceed?");

            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                boolean removed = CategoryManager.removeMainCategory(trimmedCategory);
                if (removed) {
                    removalSummary.append("Removed '").append(trimmedCategory).append("'.\n");
                } else {
                    removalSummary.append("Cannot remove '").append(trimmedCategory).append("' as it has associated transactions.\n");
                }
            } else {
                removalSummary.append("Removal of '").append(trimmedCategory).append("' cancelled.\n");
            }
        }

        if (anyAttemptedRemoval) {
            removeLabel.setText("Removal process complete:\n" + removalSummary.toString());
            removeText.clear();
        } else {
            removeLabel.setText("No categories were specified for removal.");
        }
        System.out.println("Current Main Categories: " + CategoryManager.getMainCategories());
    }
}