package controllers;

import application.BudgetTrackerUI;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import models.BudgetTracker;
import models.CategoryManager;
import models.Transaction;

import java.util.LinkedHashMap;
import java.util.List;

public class NewTransactionController {
    @FXML private TextField amountField;
    @FXML private TextField descriptionField;
    @FXML private ComboBox<String> mainCategoryBox;
    @FXML private ComboBox<String> subCategoryBox;
    @FXML private Button addTransactionButton;

    private BudgetTracker budgetTracker = new BudgetTracker();

    @FXML
    public void initialize() {
        mainCategoryBox.setOnAction(e -> {
            String selectedMain = mainCategoryBox.getValue();
            if (selectedMain != null) {
                List<String> subcategories = CategoryManager.getSubCategories(selectedMain);
                subCategoryBox.setItems(FXCollections.observableArrayList(subcategories));
            } else {
                subCategoryBox.setItems(FXCollections.observableArrayList());
            }
        });

        refreshPage();
    }

    public void refreshPage() {
        LinkedHashMap<String, List<String>> categories = CategoryManager.getCategories();
        mainCategoryBox.setItems(FXCollections.observableArrayList(categories.keySet()));
        mainCategoryBox.getSelectionModel().clearSelection();
        subCategoryBox.getItems().clear();
    }

    public void handleAddTransaction() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            String description = descriptionField.getText().trim();
            String mainCategory = mainCategoryBox.getValue();
            String subCategory = subCategoryBox.getValue();

            if (description.isEmpty() || mainCategory == null || subCategory == null) {
                System.err.println("Please complete all fields.");
                return;
            }

            if (!"Income".equalsIgnoreCase(mainCategory) && amount > budgetTracker.getRemainingBudget()) {
                System.err.println("Transaction exceeds the remaining budget!");
                return;
            }

            budgetTracker.updateRemainingBudget(amount, mainCategory);

            Transaction t = new Transaction();
            t.setAmount(amount);
            t.setDescription(description);
            t.setCategory(mainCategory, subCategory);
            t.setDate();
            budgetTracker.addTransaction(t);
            budgetTracker.saveToDatabase();

            System.out.println("Transaction saved successfully!");

            amountField.clear();
            descriptionField.clear();
            mainCategoryBox.getSelectionModel().clearSelection();

            BudgetTrackerUI.getMainController().updateRemainingBudgetDisplay();
            BudgetTrackerUI.getMainController().initialize();
            if (BudgetTrackerUI.getTransactionsController() != null) {
                BudgetTrackerUI.getTransactionsController().updateFilteredData();
            }
            if (BudgetTrackerUI.getExpensesController() != null) {
                BudgetTrackerUI.getExpensesController().updateFilteredData();
            }
            if (BudgetTrackerUI.getIncomeController() != null) {
                BudgetTrackerUI.getIncomeController().updateFilteredData();
            }
            if (BudgetTrackerUI.getPieChartsController() != null) {
                BudgetTrackerUI.getPieChartsController().refreshPieCharts();
            }

        } catch (NumberFormatException e) {
            System.err.println("Invalid amount.");
        }
    }
}