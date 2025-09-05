package controllers;

import application.BudgetTrackerUI;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class BaseLayoutController {

    @FXML
    Button newTransactionButton;
    @FXML Button homeButton;
    @FXML Button categoriesButton;
    @FXML Button transactionsButton;
    @FXML Button expensesButton;
    @FXML Button incomeButton;
    @FXML Button chartsButton;
    @FXML Button settingsButton;

    public void switchToNewTransaction() {
        BudgetTrackerUI.switchToNewTransactionScene();
    }

    public void switchToHome() {
        BudgetTrackerUI.switchToHomeScene();
    }

    public void switchToCategories() {
        BudgetTrackerUI.switchToCategoriesScene();;
    }

    public void switchToTransactions() {
        BudgetTrackerUI.switchToTransactionsScene();;
    }

    public void switchToExpenses() {
        BudgetTrackerUI.switchToExpensesScene();
    }

    public void switchToIncome() {
        BudgetTrackerUI.switchToIncomeScene();
    }

    public void switchToCharts() {
        BudgetTrackerUI.switchToPieChartsScene();
    }

    public void switchToSettingsScene() {
        BudgetTrackerUI.switchToSettingsScene();
    }
}
